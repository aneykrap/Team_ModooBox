from pydantic import BaseModel, HttpUrl
from typing import Optional

class ProfileUpdateRequest(BaseModel):
    nickname: Optional[str] = None
    profile_image_url: Optional[str] = None