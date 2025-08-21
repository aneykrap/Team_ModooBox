from sqlalchemy import Column, Integer, String, Boolean, DateTime, ForeignKey, func
from sqlalchemy.orm import relationship
from app.core.database import Base
from app.core.time import now_kst

class Team(Base):
    __tablename__ = "teams"

    id = Column(Integer, primary_key=True, index=True)
    name = Column(String(100), nullable=False)
    region_id = Column(Integer, ForeignKey("regions.id"))
    created_by = Column(Integer, ForeignKey("users.id"))
    created_at = Column(DateTime, default=now_kst)
    scheduled_at = Column(DateTime, nullable=True)

    is_created = Column(Boolean, default=False)         # 생성된 팀 여부 (예약팀 vs 실제 생성팀)
    max_capacity = Column(Integer)                      # 팀 기준값 (기본은 threshold_step1 기준)
    current_count = Column(Integer, default=0)          # 현재 참여(택배 등록) 수
    recruit_time = Column(Integer, nullable=False)      # 모집 제한 시간 (단위: 시간)

    # 새로 추가된 필드들
    current_success_stage = Column(Integer, default=0)  # 0~3 중 현재 성공한 단계
    notified_step1 = Column(Boolean, default=False)
    notified_step2 = Column(Boolean, default=False)
    notified_step3 = Column(Boolean, default=False)

    is_immediate = Column(Boolean, default=False)

    # 관계
    region = relationship("Region", backref="teams")
