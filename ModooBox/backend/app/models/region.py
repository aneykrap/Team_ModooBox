from sqlalchemy import Column, Integer, String, Float
from app.core.database import Base

class Region(Base):
    __tablename__ = "regions"

    id = Column(Integer, primary_key=True, index=True)
    province = Column(String(20), nullable=True)         # 도
    city = Column(String(20), nullable=True)             # 시
    district = Column(String(20), nullable=True)         # 면/구/읍 등
    full_name = Column(String(100), nullable=False)      # 전체 지역명

    max_recruit_time = Column(Integer, default=8)        # 팀 모집 제한 시간 (단위: 시간)

    threshold_step1 = Column(Integer, default=10)        # 1단계 기준 배송 건수
    threshold_step2 = Column(Integer, default=17)        # 2단계 기준 배송 건수
    threshold_step3 = Column(Integer, default=28)        # 3단계 기준 배송 건수

    avg_delivery_days = Column(Float, nullable=True)     # 평균 배송일
    expected_days_step1 = Column(Float, nullable=True)   # 1단계 예상 배송일
    expected_days_step2 = Column(Float, nullable=True)   # 2단계 예상 배송일
    expected_days_step3 = Column(Float, nullable=True)   # 3단계 예상 배송일
