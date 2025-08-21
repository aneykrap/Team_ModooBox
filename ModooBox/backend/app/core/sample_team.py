from app.models.team import Team
from app.models.user_team import UserTeam
from app.models.shipment import UserShipment
from app.models.region import Region
from app.core.time import now_kst  # 반드시 올바르게 import
from sqlalchemy.orm import Session
from datetime import timedelta

def create_sample_teams_for_region(region_id: int, db: Session):
    region = db.query(Region).filter(Region.id == region_id).first()
    if not region:
        return

    # 이미 팀이 있는지 확인
    existing_team = db.query(Team).filter(Team.region_id == region_id).first()
    if existing_team:
        return  # 이미 예시팀 생성된 경우 중복 생성 방지

    creator_id = 1
    recruit_time = 720  # 넉넉하게

    sample_teams = [
        {"name": f"{region.full_name} 1단계 성공팀", "count": region.threshold_step1, "stage": 1, "is_created": True},
        {"name": f"{region.full_name} 2단계 성공팀", "count": region.threshold_step2, "stage": 2, "is_created": True},
        {"name": f"{region.full_name} 3단계 성공팀", "count": region.threshold_step3, "stage": 3, "is_created": True},
        {"name": f"{region.full_name} 예약팀", "count": 0, "stage": 0, "is_created": False},
    ]

    for team_info in sample_teams:
        is_created = team_info["is_created"]
        now = now_kst()

        team = Team(
            name=team_info["name"],
            region_id=region_id,
            created_by=creator_id,
            created_at=now,
            scheduled_at=(now + timedelta(days=3)) if not is_created else None,
            is_created=is_created,
            max_capacity=region.threshold_step3,
            current_count=team_info["count"],
            recruit_time=recruit_time,
            current_success_stage=team_info["stage"],
            notified_step1=team_info["stage"] >= 1,
            notified_step2=team_info["stage"] >= 2,
            notified_step3=team_info["stage"] >= 3,
            is_immediate=is_created
        )

        db.add(team)
        db.commit()
        db.refresh(team)

        if is_created and team_info["count"] > 0:
            for i in range(team_info["count"]):
                user_id = 9001 + (i % 30)

                db.add(UserTeam(
                    user_id=user_id,
                    team_id=team.id,
                    joined_at=now_kst(),
                    payback_received=500
                ))

                db.add(UserShipment(
                    user_id=user_id,
                    team_id=team.id,
                    shipping_address=f"{region.full_name} 가상주소",
                    order_number=f"EX-{team.id}-{user_id}",
                    is_verified=True,
                    image_url="https://example.com/sample.jpg",
                    verified_at=now_kst(),
                    created_at=now_kst()
                ))

            db.commit()
