from pydantic import BaseModel
from typing import Optional
from datetime import datetime

class TeamCreateRequest(BaseModel):
    region_id: int
    is_immediate: bool
    scheduled_at: Optional[datetime] = None
    # recruit_time: int
