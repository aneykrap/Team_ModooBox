from sqlalchemy import Column, Integer, DateTime, ForeignKey, func
from sqlalchemy.orm import relationship
from app.core.database import Base
from app.core.time import now_kst

class UserTeam(Base):
    __tablename__ = "user_teams"

    user_id = Column(Integer, ForeignKey("users.id"), primary_key=True)
    team_id = Column(Integer, ForeignKey("teams.id"), primary_key=True)
    joined_at = Column(DateTime, default=now_kst)
    payback_received = Column(Integer, default=0)

    user = relationship("User", backref="user_teams")
    team = relationship("Team", backref="user_teams")
