from pydantic import BaseModel

class NotiUpdateRequest(BaseModel):
    team_created_alert: bool
    team_result_alert: bool