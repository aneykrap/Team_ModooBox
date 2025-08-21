from sqlalchemy import Column, Integer, Boolean, ForeignKey
from sqlalchemy.orm import relationship
from app.core.database import Base

class UserNoti(Base):
    __tablename__ = "user_noti"

    user_id = Column(Integer, ForeignKey("users.id", ondelete="CASCADE"), primary_key=True)
    team_created_alert = Column(Boolean, default=True)
    team_result_alert = Column(Boolean, default=True)

    user = relationship("User", back_populates="noti_setting")
