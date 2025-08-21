from pydantic import BaseModel

class ShipmentRegisterRequest(BaseModel):
    team_id: int
    order_number: str
    shipping_address: str
    shipping_cost: int
    image_url: str
