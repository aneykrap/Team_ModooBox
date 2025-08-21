from fastapi import APIRouter, Query, Depends
from sqlalchemy.orm import Session
from app.core.database import SessionLocal
from app.models.region import Region

router = APIRouter()

def get_db():
    db = SessionLocal()
    try:
        yield db
    finally:
        db.close()

@router.get("/regions")
def search_regions(query: str = Query(..., min_length=1), db: Session = Depends(get_db)):
    search = f"%{query}%"
    results = db.query(Region).filter(
        Region.province.like(search) |
        Region.city.like(search) |
        Region.district.like(search) |
        Region.full_name.like(search)
    ).limit(20).all()
    return [{"id": r.id, "name": r.full_name} for r in results]
