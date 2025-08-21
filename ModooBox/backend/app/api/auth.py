from fastapi import APIRouter, Request, HTTPException
from fastapi.responses import RedirectResponse
from pydantic import BaseModel
import httpx
from app.core import config
from app.core.jwt import create_access_token, create_refresh_token
from sqlalchemy.orm import Session
from app.models.user import User
from app.models.interest import UserInterestRegion
from app.core.database import SessionLocal
from sqlalchemy.orm import Session
from datetime import timedelta
from app.models.user_noti import UserNoti
from app.core.jwt import create_access_token, create_refresh_token, decode_token
from fastapi import Depends
from app.core.deps import get_current_user

router = APIRouter(prefix="/auth", tags=["Auth"])


class KakaoLoginRequest(BaseModel):
    kakao_access_token: str

@router.post("/kakao/app-login")
async def kakao_app_login(payload: KakaoLoginRequest):
    kakao_access_token = payload.kakao_access_token

    async with httpx.AsyncClient() as client:
        user_res = await client.get(
            "https://kapi.kakao.com/v2/user/me",
            headers={"Authorization": f"Bearer {kakao_access_token}"}
        )

    if user_res.status_code != 200:
        raise HTTPException(status_code=400, detail="카카오 사용자 정보 조회 실패")

    user_info = user_res.json()
    kakao_id = user_info["id"]
    nickname = user_info["properties"]["nickname"]
    profile_image_url = user_info["properties"].get("profile_image", "")

    db: Session = SessionLocal()
    user = db.query(User).filter(User.kakao_id == kakao_id).first()

    if not user:
        user = User(
            kakao_id=kakao_id,
            nickname=nickname,
            profile_image_url=profile_image_url,
            total_payback=0
        )
        db.add(user)
        db.commit()
        db.refresh(user)

    access_token = create_access_token(data={"user_id": user.id}, expires_delta=timedelta(minutes=60))
    refresh_token = create_refresh_token(data={"user_id": user.id}, expires_delta=timedelta(days=7))

    has_interest_region = db.query(UserInterestRegion).filter_by(user_id=user.id).first() is not None

    return {
        "user_id": user.id,
        "nickname": user.nickname,
        "access_token": access_token,
        "refresh_token": refresh_token,
        "has_interest_region": has_interest_region,
        "message": "로그인 성공"
    }

@router.post("/refresh")
def refresh_token(request: Request):
    # 헤더에서 refresh_token 추출
    auth_header = request.headers.get("Authorization")
    if not auth_header or not auth_header.startswith("Bearer "):
        raise HTTPException(status_code=401, detail="Refresh token not provided")

    token = auth_header[len("Bearer "):]

    # 토큰 디코딩 및 검증
    payload = decode_token(token)
    if not payload or "user_id" not in payload:
        raise HTTPException(status_code=401, detail="Invalid refresh token")

    user_id = payload["user_id"]

    # 새 access_token 생성
    new_access_token = create_access_token(
        {"user_id": user_id},
        expires_delta=timedelta(minutes=config.ACCESS_TOKEN_EXPIRE_MINUTES)
    )

    return {
        "access_token": new_access_token,
        "message": "Access token refreshed successfully"
    }


# jwt 테스트용
@router.get("/my-page")
def my_page(user: User = Depends(get_current_user)):
    return {
        "user_id": user.id,
        "nickname": user.nickname,
        "total_payback": user.total_payback
    }