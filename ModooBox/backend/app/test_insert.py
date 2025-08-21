from app.core.database import SessionLocal
from app.models.user import User
from app.models.region import Region
from app.models.team import Team

# DB 세션 시작
db = SessionLocal()

try:
    # 1. Region 하나 추가
    region = Region(name="강원도 춘천시 동산면", min_threshold=10, max_recruit_time=8)
    db.add(region)
    db.commit()
    db.refresh(region)

    # 2. User 하나 추가
    user = User(kakao_id="kakao_test_1", nickname="테스트유저", profile_image_url=None)
    db.add(user)
    db.commit()
    db.refresh(user)

    # 3. Team 하나 추가 (region + user FK 연결)
    team = Team(
        name="춘천 배송팀 A",
        region_id=region.id,
        created_by=user.id,
        is_created=True,
        max_capacity=20,
        current_count=1,
        recruit_time=4
    )
    db.add(team)
    db.commit()
    db.refresh(team)

    print("✅ 테스트 데이터 삽입 완료!")
    print(f"User: {user.id}, Region: {region.id}, Team: {team.id}")

except Exception as e:
    print("❌ 오류 발생:", e)
    db.rollback()

finally:
    db.close()
