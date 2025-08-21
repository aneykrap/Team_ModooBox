from sqlalchemy import Column, Integer, ForeignKey
from app.core.database import Base
from sqlalchemy.orm import relationship

class UserInterestRegion(Base):
    __tablename__ = "user_interest_regions"

    user_id = Column(Integer, ForeignKey("users.id"), primary_key=True)
    region_id = Column(Integer, ForeignKey("regions.id"), primary_key=True)

    region = relationship("Region") 