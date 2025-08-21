from fastapi import APIRouter, Depends, HTTPException, UploadFile, File
from sqlalchemy.orm import Session
from app.core.database import SessionLocal
from app.core.deps import get_current_user
from app.models.interest import UserInterestRegion
from app.core.deps import get_current_user, get_db
from sqlalchemy import func
from app.models.user import User
from app.models.team import Team
from app.models.user_team import UserTeam
from app.models.region import Region
from app.schemas.user import ProfileUpdateRequest

router = APIRouter(prefix="/mypage", tags=["MyPage"])


@router.get("/")
def get_user_mypage(
    current_user: User = Depends(get_current_user),
    db: Session = Depends(get_db)
):
    """유저 마이페이지 정보 조회 API"""
    user_id = current_user.id

    # 전체 참여 팀 수
    joined_teams = db.query(UserTeam).filter(UserTeam.user_id == user_id).all()
    joined_team_count = len(joined_teams)

    # 페이백 받은 팀만 집계
    success_teams = [t for t in joined_teams if t.payback_received > 0]
    success_team_count = len(success_teams)

    # 총 페이백 금액
    total_payback = sum(t.payback_received for t in success_teams)

    return {
        "nickname": current_user.nickname,
        "profile_image_url": current_user.profile_image_url,
        "total_payback": total_payback,
        "success_team_count": success_team_count,
        "joined_team_count": joined_team_count
    }


@router.get("/teams")
def get_participated_teams(current_user: User = Depends(get_current_user)):
    """사용자가 참여한 팀 목록 조회 API
    - is_success는 페이백 받은 금액이 있는지 여부로 판단
    """
    db: Session = SessionLocal()

    joined_teams = (
        db.query(UserTeam)
        .filter(UserTeam.user_id == current_user.id)
        .all()
    )

    team_list = []
    for record in joined_teams:
        team = db.query(Team).filter(Team.id == record.team_id).first()
        region = db.query(Region).filter(Region.id == team.region_id).first()
        team_list.append({
            "team_id": team.id,
            "team_name": team.name,
            "region_name": region.full_name,
            "joined_at": record.joined_at,
            "payback_received": record.payback_received,
            "is_success": record.payback_received > 0,
            "current_count": team.current_count,
            "max_capacity": team.max_capacity
        })

    return {"participated_teams": team_list}


@router.get("/payback")
def get_total_payback(
    current_user: User = Depends(get_current_user),
    db: Session = Depends(get_db)
):
    """유저의 누적 페이백 금액 조회 API"""
    total = db.query(func.sum(UserTeam.payback_received))\
          .filter(UserTeam.user_id == current_user.id)\
          .scalar() or 0


    return {
        "total_payback": total
    }

# 프로필 정보 수정
@router.put("/profile")
def update_user_profile(
    data: ProfileUpdateRequest,
    db: Session = Depends(get_db),
    current_user: User = Depends(get_current_user)
):
    user = db.query(User).filter(User.id == current_user.id).first()

    if data.nickname:
        user.nickname = data.nickname
    if data.profile_image_url:
        user.profile_image_url = data.profile_image_url

    db.commit()
    db.refresh(user)

    return {"message": "프로필이 성공적으로 수정되었습니다."}