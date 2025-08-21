from fastapi import APIRouter, Depends, HTTPException, Query
from sqlalchemy.orm import Session
from app.core.database import SessionLocal
from app.core.deps import get_current_user
from app.core.deps import get_db
from app.models.user import User
from app.models.interest import UserInterestRegion
from app.models.region import Region
from app.models.team import Team
from app.schemas.team_req import TeamCreateRequest
from app.models.like import UserLike
from fastapi import Path
from datetime import datetime
from datetime import timedelta, timezone
from app.models.user_team import UserTeam
from app.models.user_noti import UserNoti
from sqlalchemy.exc import IntegrityError
from app.core.fcm import notify_team_created
from app.core.fcm import send_fcm

router = APIRouter(prefix="/teams", tags=["Teams"])

KST = timezone(timedelta(hours=9))

@router.get("/by-interest")
def get_main_team_list_by_interest(current_user: User = Depends(get_current_user)):
    db: Session = SessionLocal()

    interest_regions = db.query(UserInterestRegion).filter(
        UserInterestRegion.user_id == current_user.id
    ).all()
    region_ids = [r.region_id for r in interest_regions]

    if not region_ids:
        return {"regions": []}

    result = []

    for region_id in region_ids:
        region = db.query(Region).filter(Region.id == region_id).first()
        if not region:
            continue

        teams = db.query(Team).filter(
            Team.region_id == region_id,
            (Team.is_created == True) | (Team.is_immediate == False)
        ).all()

        team_data = []
        for team in teams:
            is_opened = team.is_created is True
            expected_open_time = None
            favorite_count = None
            is_favorite = False

            if not is_opened:
                expected_open_time = team.scheduled_at.isoformat() if team.scheduled_at else None
                favorite_count = db.query(UserLike).filter_by(team_id=team.id).count()
                is_favorite = db.query(UserLike).filter_by(
                    team_id=team.id, user_id=current_user.id
                ).first() is not None

            team_data.append({
                "id": team.id,
                "isOpened": is_opened,
                "location": region.full_name,
                "createdAt": team.created_at.isoformat() if team.created_at else None,
                "recruitTime": team.recruit_time,  # 단위: 시간
                "expectedOpenTime": expected_open_time,
                "currentPeople": team.current_count,
                "targetPeople": team.max_capacity,
                "favoriteCount": favorite_count,
                "isFavorite": is_favorite
            })

        result.append({
            "region_id": region.id,
            "region_name": region.full_name,
            "teams": team_data
        })

    return {"regions": result}



@router.get("/me")
def get_my_teams(
    db: Session = Depends(get_db),
    current_user = Depends(get_current_user)
):
    # 1️⃣ 참여 중인 팀 목록 (is_created=True)
    user_teams = db.query(UserTeam).filter_by(user_id=current_user.id).all()
    joined_teams = []
    for ut in user_teams:
        team = db.query(Team).filter(Team.id == ut.team_id, Team.is_created == True).first()
        if team:
            region = db.query(Region).filter(Region.id == team.region_id).first()
            joined_teams.append({
                "team_id": team.id,
                "region_name": region.full_name if region else "",
                "created_at": team.created_at.isoformat() if team.created_at else None,
                "recruit_time": team.recruit_time,  # 단위: 시간
                "current_count": team.current_count,
                "max_capacity": team.max_capacity
            })

    # 2️⃣ 찜한 예약 팀 목록 (is_created=False)
    user_likes = db.query(UserLike).filter_by(user_id=current_user.id).all()
    liked_teams = []
    for like in user_likes:
        team = db.query(Team).filter(
            Team.id == like.team_id,
            Team.is_created == False,
            Team.is_immediate == False
        ).first()
        if team:
            region = db.query(Region).filter(Region.id == team.region_id).first()
            liked_count = db.query(UserLike).filter_by(team_id=team.id).count()

            liked_teams.append({
                "team_id": team.id,
                "region_name": region.full_name if region else "",
                "scheduled_at": team.scheduled_at.isoformat() if team.scheduled_at else None,
                "liked_count": liked_count
            })

    return {
        "joined_teams": joined_teams,
        "liked_teams": liked_teams
    }

@router.post("/create")
def create_team(
    data: TeamCreateRequest,
    db: Session = Depends(get_db),
    current_user: User = Depends(get_current_user)
):
    # 1️⃣ 지역 유효성 확인
    region = db.query(Region).filter(Region.id == data.region_id).first()
    if not region:
        raise HTTPException(404, detail="해당 지역이 존재하지 않습니다.")

    # 2️⃣ 모집 시간 설정
    recruit_time = region.max_recruit_time  # 시간 단위 (예: 8)

    if data.is_immediate:
        scheduled_at = datetime.now(KST)
    else:
        if not data.scheduled_at:
            raise HTTPException(400, detail="예약 생성 시간은 필수입니다.")

        if data.scheduled_at.tzinfo is None:
            scheduled_at = data.scheduled_at.replace(tzinfo=KST)  # KST로 간주
        else:
            scheduled_at = data.scheduled_at.astimezone(KST)  # 시간대 변환

    # 4️⃣ 팀 생성
    team = Team(
        name=region.full_name,
        region_id=data.region_id,
        created_by=current_user.id,
        scheduled_at=scheduled_at,
        is_created=False,
        recruit_time=recruit_time,
        current_count=0,
        max_capacity=region.threshold_step1,  # ✅ 1단계 기준으로 설정
        current_success_stage=0,              # ✅ 초기값
        notified_step1=False,
        notified_step2=False,
        notified_step3=False,
        is_immediate=data.is_immediate        # ✅ 요청값 반영
    )

    db.add(team)
    db.commit()
    db.refresh(team)


    return {
        "team_id": team.id,
        "is_created": team.is_created,
        "scheduled_at": team.scheduled_at,
        "message": "팀 생성 요청이 완료되었습니다."
    }

# 찜 추가 API
@router.post("/{team_id}/like")
def like_reserved_team(
    team_id: int = Path(...),
    current_user: User = Depends(get_current_user),
    db: Session = Depends(get_db)
):
    team = db.query(Team).filter(Team.id == team_id).first()

    if not team:
        raise HTTPException(status_code=404, detail="해당 팀이 존재하지 않습니다")

    if team.is_created:
        raise HTTPException(status_code=400, detail="이미 생성된 팀은 찜할 수 없습니다")

    existing_like = db.query(UserLike).filter_by(
        user_id=current_user.id, team_id=team_id
    ).first()

    if existing_like:
        raise HTTPException(status_code=400, detail="이미 찜한 팀입니다")

    like = UserLike(
        user_id=current_user.id,
        team_id=team_id,
        liked_at=datetime.utcnow()
    )
    db.add(like)
    db.commit()

    return {"message": "찜이 완료되었습니다."}


# 찜 취소 API
@router.delete("/{team_id}/like")
def unlike_reserved_team(
    team_id: int = Path(...),
    current_user: User = Depends(get_current_user),
    db: Session = Depends(get_db)
):
    like = db.query(UserLike).filter_by(
        user_id=current_user.id,
        team_id=team_id
    ).first()

    if not like:
        raise HTTPException(status_code=404, detail="찜 기록이 없습니다")

    db.delete(like)
    db.commit()
    return {"message": "찜이 취소되었습니다."}


# 팀 검색
@router.get("/search")
def search_teams_by_region(
    region_name: str = Query(..., description="full_name 기준 지역명"),
    db: Session = Depends(get_db)
):
    region = db.query(Region).filter(Region.full_name == region_name).first()
    if not region:
        raise HTTPException(status_code=404, detail="해당 지역을 찾을 수 없습니다.")

    # 열린 팀 (is_created = True)
    opened_teams = db.query(Team).filter(
        Team.region_id == region.id,
        Team.is_created == True
    ).all()

    opened = [
        {
            "team_id": t.id,
            "created_at": t.created_at.isoformat() if t.created_at else None,
            "recruit_time": t.recruit_time,
            "current_count": t.current_count,
            "max_capacity": t.max_capacity
        }
        for t in opened_teams
    ]

    # 예약된 팀 (is_created = False)
    reserved_teams = db.query(Team).filter(
        Team.region_id == region.id,
        Team.is_created == False,
        Team.is_immediate == False
    ).all()

    reserved = [
        {
            "team_id": t.id,
            "scheduled_at": t.scheduled_at.isoformat() if t.scheduled_at else None,
            "liked_count": db.query(UserLike).filter_by(team_id=t.id).count()
        }
        for t in reserved_teams
    ]

    return {
        "region_name": region.full_name,
        "opened_teams": opened,
        "reserved_teams": reserved
    }


# 팀 세부정보 조회
@router.get("/{team_id}/detail")
def get_team_detail(team_id: int = Path(...), 
                    db: Session = Depends(get_db),
                    current_user: User = Depends(get_current_user)):
    team = db.query(Team).filter(Team.id == team_id).first()
    if not team:
        raise HTTPException(404, detail="해당 팀이 존재하지 않습니다.")

    # ✅ 예약된 팀이면 상세페이지 제공 안 함
    if not team.is_created and not team.is_immediate:
        raise HTTPException(400, detail="아직 생성되지 않은 팀입니다.")

    region = db.query(Region).filter(Region.id == team.region_id).first()
    if not region:
        raise HTTPException(404, detail="해당 지역 정보가 존재하지 않습니다.")
    

        # ✅ 유저 참여 여부 확인
    is_participant = db.query(UserTeam).filter_by(
        user_id=current_user.id,
        team_id=team.id
    ).first() is not None

    user_state = "Joined" if is_participant else "NotJoined"

    # ✅ 모집 실패 여부 판단
    created_time = team.created_at
    is_failed = False
    if created_time:
        deadline = created_time + timedelta(hours=team.recruit_time)
        is_failed = datetime.utcnow() > deadline and team.current_success_stage == 0

    # ✅ 팀 상태 판단
    if is_failed:
        team_state = "Failed"
    elif team.current_success_stage == 3:
        team_state = "ThirdStageSuccess"
    elif team.current_success_stage == 2:
        team_state = "SecondStageSuccess"
    elif team.current_success_stage == 1:
        team_state = "FirstStageSuccess"
    else:
        team_state = "NotSuccess"

    return {
        "team_id": team.id,
        "region_name": region.full_name,
        "current_count": team.current_count,
        "max_capacity": team.max_capacity,
        "created_at": team.created_at.isoformat() if team.created_at else None,
        "max_recruit_time": region.max_recruit_time,
        "avg_delivery_days": region.avg_delivery_days,
        "user_state": user_state,     # 👈 유저 참여 상태
        "team_state": team_state,     # 👈 팀 단계 상태
        "delivery_steps": [
            {
                "threshold": region.threshold_step1,
                "expected_days": region.expected_days_step1
            },
            {
                "threshold": region.threshold_step2,
                "expected_days": region.expected_days_step2
            },
            {
                "threshold": region.threshold_step3,
                "expected_days": region.expected_days_step3
            }
        ]
    }
