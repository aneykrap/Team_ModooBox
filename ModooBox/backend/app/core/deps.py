from fastapi import Request, HTTPException
from app.core.jwt import decode_token
from app.core.database import SessionLocal
from app.models.user import User


# JWT 토큰을 검사해서 현재 로그인한 유저 객체 반환
def get_current_user(request: Request):
    auth_header = request.headers.get("Authorization")
    if not auth_header or not auth_header.startswith("Bearer "):
        raise HTTPException(status_code=401, detail="No authorization token")
    
    token = auth_header[len("Bearer "):]
    payload = decode_token(token)
    if not payload or "user_id" not in payload:
        raise HTTPException(status_code=401, detail="Invalid token")

    db = SessionLocal()
    user = db.query(User).filter(User.id == payload["user_id"]).first()
    if not user:
        raise HTTPException(status_code=404, detail="User not found")
    
    return user

# DB 세션을 의존성으로 주입하는 함수
def get_db():
    db = SessionLocal()
    try:
        yield db
    finally:
        db.close()