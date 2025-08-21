from sqlalchemy import Column, Integer, ForeignKey, DateTime
from app.core.database import Base

class UserLike(Base):
    __tablename__ = "user_likes"

    user_id = Column(Integer, ForeignKey("users.id"), primary_key=True)
    team_id = Column(Integer, ForeignKey("teams.id"), primary_key=True)
    liked_at = Column(DateTime)
