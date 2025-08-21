from sqlalchemy import Column, Integer, String, Text, Boolean, DateTime, ForeignKey
from sqlalchemy.orm import relationship
from sqlalchemy.sql import func
from app.core.database import Base
from app.core.time import now_kst

class UserShipment(Base):
    __tablename__ = "user_shipments"

    id = Column(Integer, primary_key=True, index=True)
    user_id = Column(Integer, ForeignKey("users.id"), nullable=False)
    team_id = Column(Integer, ForeignKey("teams.id"), nullable=False)

    order_number = Column(String(100), unique=True, nullable=False)
    shipping_address = Column(Text, nullable=False)

    is_verified = Column(Boolean, default=False)
    image_url = Column(Text, nullable=True)  # 실제 저장 안 해도 nullable 허용
    verified_at = Column(DateTime, nullable=True)
    created_at = Column(DateTime, default=now_kst)

    user = relationship("User", backref="shipments")
    team = relationship("Team", backref="shipments")
