from fastapi import APIRouter, Depends, HTTPException
from sqlalchemy.orm import Session
from app.core.database import SessionLocal
from app.core.deps import get_current_user
from app.models.interest import UserInterestRegion
from app.core.deps import get_current_user, get_db
from app.core.sample_team import create_sample_teams_for_region
from app.models.user import User
from app.models.user_noti import UserNoti
from app.models.team import Team
from datetime import datetime
from app.schemas.user_noti import NotiUpdateRequest
from app.schemas.token import DeviceTokenRequest

router = APIRouter(prefix="/user", tags=["User"])

@router.get("/interests")
def get_interest_regions(current_user: User = Depends(get_current_user)):
    """유저 관심 지역 조회 API"""
    db: Session = SessionLocal()
    
    interests = db.query(UserInterestRegion).filter(
        UserInterestRegion.user_id == current_user.id
    ).all()

    result = [
        {
            "region_id": i.region_id,
            "region_name": i.region.full_name  # 조인된 이름
        }
        for i in interests
    ]

    return {
        "count": len(result),
        "interests": result
    }


@router.post("/interests")
def update_interest_regions(
    payload: dict,
    current_user: User = Depends(get_current_user),
):
    """유저 관심 지역 저장 API"""
    region_ids = set(payload.get("region_ids", []))
    if not (1 <= len(region_ids) <= 5):
        raise HTTPException(status_code=400, detail="관심 지역은 1개 이상 5개 이하로 설정해야 합니다.")

    db: Session = SessionLocal()

    # 현재 등록된 관심 지역
    existing = db.query(UserInterestRegion).filter(
        UserInterestRegion.user_id == current_user.id
    ).all()
    existing_ids = {r.region_id for r in existing}

    # 추가할 지역
    to_add = region_ids - existing_ids
    # 삭제할 지역
    to_delete = existing_ids - region_ids

    # 삭제
    if to_delete:
        db.query(UserInterestRegion).filter(
            UserInterestRegion.user_id == current_user.id,
            UserInterestRegion.region_id.in_(to_delete)
        ).delete(synchronize_session=False)

    # 추가
    for region_id in to_add:
        db.add(UserInterestRegion(user_id=current_user.id, region_id=region_id))

        # ✅ 해당 지역에 예시팀이 없을 경우만 자동 생성
        team_exists = db.query(Team).filter(Team.region_id == region_id).first()
        if not team_exists:
            create_sample_teams_for_region(region_id, db)

    db.commit()

    return {
        "message": "관심 지역이 업데이트되었습니다.",
        "added": list(to_add),
        "removed": list(to_delete),
        "current_total": len(region_ids)
    }


@router.patch("/noti-settings")
def update_noti_settings(
    data: NotiUpdateRequest,
    db: Session = Depends(get_db),
    current_user = Depends(get_current_user)
):
    noti = db.query(UserNoti).filter_by(user_id=current_user.id).first()

    if not noti:
        noti = UserNoti(
            user_id=current_user.id,
            team_created_alert=data.team_created_alert,
            team_result_alert=data.team_result_alert
        )
        db.add(noti)
    else:
        noti.team_created_alert = data.team_created_alert
        noti.team_result_alert = data.team_result_alert

    db.commit()

    return {
        "user_id": current_user.id,
        "team_created_alert": noti.team_created_alert,
        "team_result_alert": noti.team_result_alert,
        "message": "알림 설정이 업데이트되었습니다."
    }

@router.post("/device-token")
def save_device_token(
    request: DeviceTokenRequest,
    db: Session = Depends(get_db),
    user: User = Depends(get_current_user)
):
    try:
        user.device_token = request.token
        db.merge(user)
        db.commit()
        return {"message": "Device token saved"}
    except Exception as e:
        raise HTTPException(status_code=500, detail=f"토큰 저장 실패: {str(e)}")

