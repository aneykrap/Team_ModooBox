from sqlalchemy import Column, Integer, String, DateTime
from sqlalchemy.sql import func
from app.core.database import Base
from app.core.time import now_kst
from sqlalchemy.orm import relationship

class User(Base):
    __tablename__ = "users"

    id = Column(Integer, primary_key=True, index=True)
    kakao_id = Column(String(50), unique=True, nullable=False)
    nickname = Column(String(100), nullable=False)
    profile_image_url = Column(String(255), nullable=True)
    created_at = Column(DateTime, default=now_kst)
    total_payback = Column(Integer, default=0)
    device_token = Column(String(255), nullable=True)

    noti_setting = relationship(
    "UserNoti",
    uselist=False,
    back_populates="user",
    cascade="all, delete"
    )
