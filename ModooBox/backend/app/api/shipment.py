from fastapi import APIRouter, Depends, HTTPException, UploadFile, File, Form
from sqlalchemy.orm import Session
from datetime import datetime, timedelta, date

from app.core.gpt import extract_shipping_info_from_image
from app.core.deps import get_db
from app.core.deps import get_current_user
from app.models.shipment import UserShipment
from app.models.team import Team
from app.models.user import User
from app.models.user_team import UserTeam
from app.models.region import Region
from app.core.fcm import notify_team_created
from app.models.interest import UserInterestRegion
from app.models.user_noti import UserNoti
from app.core.fcm import notify_team_level_success

router = APIRouter(prefix="/shipments", tags=["Shipments"])

@router.post("/extract")
async def extract_from_image(
    team_id: int = Form(...),
    image_file: UploadFile = File(...),
    db: Session = Depends(get_db),
    current_user: User = Depends(get_current_user)
):
        # 🔍 로그로 요청 데이터 확인
    print("==== /extract 요청 도착 ====")
    print(f"team_id: {team_id} (type: {type(team_id)})")
    print(f"image_file filename: {image_file.filename}")
    print(f"image_file content_type: {image_file.content_type}")
    print(f"user_id: {current_user.id}")

    team = db.query(Team).filter(Team.id == team_id).first()
    if not team:
        raise HTTPException(404, detail="해당 팀이 존재하지 않습니다.")

    region = db.query(Region).filter(Region.id == team.region_id).first()
    if not region:
        raise HTTPException(404, detail="해당 팀의 지역 정보를 찾을 수 없습니다.")

    try:
        result = await extract_shipping_info_from_image(image_file.file)
        extracted_order_number = result["order_number"]
        extracted_shipping_address = result["shipping_address"]
        extracted_shipped_date = result["shipped_date"]  # datetime.date 객체라고 가정
    except Exception as e:
        raise HTTPException(500, detail={
            "code": "GPT_EXTRACTION_FAIL",
            "message": f"GPT 추출 실패: {str(e)}"
        })
    
    # ✅ 필수 필드 존재 여부 확인
    if not extracted_order_number:
        raise HTTPException(400, detail={
            "code": "MISSING_ORDER_NUMBER",
            "message": "주문번호를 인식하지 못했습니다."
        })

    if not extracted_shipped_date:
        raise HTTPException(400, detail={
            "code": "MISSING_SHIPPED_DATE",
            "message": "주문일자를 인식하지 못했습니다."
        })

    if not extracted_shipping_address:
        raise HTTPException(400, detail={
            "code": "MISSING_ADDRESS",
            "message": "배송지를 인식하지 못했습니다."
        })

    today = date.today()
    yesterday = today - timedelta(days=1)

    # 문자열인 경우 datetime.date로 변환
    try:
        if isinstance(extracted_shipped_date, str):
            extracted_shipped_date = datetime.strptime(extracted_shipped_date, "%Y-%m-%d").date()
    except Exception as e:
        raise HTTPException(400, detail={
            "code": "INVALID_DATE_FORMAT",
            "message": f"날짜 형식이 올바르지 않습니다: {extracted_shipped_date}"
        })

    # ✅ C1: 주문일자 체크
    if extracted_shipped_date < yesterday or extracted_shipped_date > today:
        raise HTTPException(400, detail={
            "code": "ORDER_DATE_INVALID",
            "message": "주문일자는 오늘 또는 어제만 허용됩니다."
        })
    # ✅ C2: 주문번호 중복 체크
    duplicate = db.query(UserShipment).filter(UserShipment.order_number == extracted_order_number).first()
    if duplicate:
        raise HTTPException(400, detail={
            "code": "ORDER_DUPLICATE",
            "message": "해당 주문번호는 이미 등록된 번호입니다."
        })
    # ✅ C3: 목적지 주소 체크
    if region.full_name not in extracted_shipping_address:
        raise HTTPException(400, detail={
            "code": "ADDRESS_MISMATCH",
            "message": "주소가 팀의 목적지와 일치하지 않습니다."
        })


    # 등록 진행
    shipment = UserShipment(
        user_id=current_user.id,
        team_id=team_id,
        order_number=extracted_order_number,
        shipping_address=extracted_shipping_address,
        is_verified=False,
        image_url="",
        verified_at=None
    )
    db.add(shipment)

    # ✅ 팀 최초 생성 트리거: 방장이 택배 등록하면 is_created → True
    if not team.is_created and team.created_by == current_user.id:
        team.is_created = True

        # ✅ 팀 생성 알림 전송
        interested_users = db.query(User).join(UserInterestRegion).join(UserNoti).filter(
            UserInterestRegion.region_id == team.region_id,
            User.device_token.isnot(None),
            UserNoti.team_created_alert == True
        ).all()

        for user in interested_users:
            try:
                notify_team_created(user.device_token, region.full_name)
            except Exception as e:
                print(f"[FCM Error - TEAM CREATED] user_id={user.id} | {e}")


    user_team = db.query(UserTeam).filter_by(user_id=current_user.id, team_id=team_id).first()
    if not user_team:
        user_team = UserTeam(user_id=current_user.id, team_id=team_id, payback_received=0)
        db.add(user_team)

    team.current_count += 1

    # 🚀 단계 성공 체크 및 알림
    if not team.notified_step1 and team.current_count >= region.threshold_step1:
        team.current_success_stage = max(team.current_success_stage, 1)
        team.notified_step1 = True
        notify_team_level_to_members(db, team.id, 1)

    if not team.notified_step2 and team.current_count >= region.threshold_step2:
        team.current_success_stage = max(team.current_success_stage, 2)
        team.notified_step2 = True
        notify_team_level_to_members(db, team.id, 2)

    if not team.notified_step3 and team.current_count >= region.threshold_step3:
        team.current_success_stage = max(team.current_success_stage, 3)
        team.notified_step3 = True
        notify_team_level_to_members(db, team.id, 3)

    db.commit()
    db.refresh(shipment)

    return {
        "shipment_id": shipment.id,
        "order_number": shipment.order_number,
        "shipping_address": shipment.shipping_address,
        "shipped_date": str(extracted_shipped_date),
        "message": "택배 정보 등록 완료 (팀 생성됨)"
    }


def notify_team_level_to_members(db: Session, team_id: int, level: int):

    users = db.query(User).join(UserTeam).join(UserNoti).filter(
        UserTeam.team_id == team_id,
        User.device_token.isnot(None),
        UserNoti.team_result_alert == True
    ).all()

    for user in users:
        notify_team_level_success(user.device_token, level)
