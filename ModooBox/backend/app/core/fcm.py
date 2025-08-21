import firebase_admin
from firebase_admin import credentials, messaging

# 1. 초기화 (앱당 1회만 실행되도록)
def initialize_firebase():
    if not firebase_admin._apps:
        cred = credentials.Certificate("modoobox-admin.json")
        firebase_admin.initialize_app(cred)

# 2. 공통 전송 함수
def send_fcm(token: str, title: str, body: str, data: dict = None, image_url: str = None):
    initialize_firebase()
    message = messaging.Message(
        notification=messaging.Notification(title=title, body=body, image=image_url),
        data=data or {},
        token=token,
    )
    try:
        response = messaging.send(message)
        print("✅ FCM 전송 성공:", response)
        return response
    except Exception as e:
        print("❌ FCM 전송 실패:", e)
        return None

# 3. 상황별 래퍼 함수들
def notify_team_created(token: str, region_name: str):
    return send_fcm(
        token, "📦 새로운 팀 생성!", f"{region_name} 지역에 새 팀이 열렸어요!", {"type": "TEAM_CREATED"}
    )

def notify_team_level_success(token: str, level: int):
    messages = {
        1: "🎯 1단계 달성!",
        2: "🚀 2단계 달성!",
        3: "🏆 3단계 달성!"
    }
    return send_fcm(
        token, "🎉 팀 단계 성공!", messages.get(level, "팀이 단계를 달성했어요!"), {"type": "TEAM_LEVEL", "level": str(level)}
    )

def notify_team_failed(token: str, team_name: str):
    return send_fcm(
        token, "😢 팀 실패", f"{team_name} 팀이 제한시간 내에 실패했어요.", {"type": "TEAM_FAILED"}
    )

def notify_reserved_team_created(token: str, team_name: str):
    return send_fcm(
        token, "💡 찜한 팀 생성!", f"{team_name} 팀이 드디어 생성되었어요.", {"type": "FAVORITE_TEAM_CREATED"}
    )
