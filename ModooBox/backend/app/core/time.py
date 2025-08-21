from datetime import datetime
import pytz

def now_kst():
    KST = pytz.timezone("Asia/Seoul")
    return datetime.now(KST).replace(tzinfo=None)  # SQLAlchemy는 tz-aware datetime을 싫어함
