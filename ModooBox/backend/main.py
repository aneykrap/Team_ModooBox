from fastapi import FastAPI
from fastapi.openapi.utils import get_openapi
from fastapi.staticfiles import StaticFiles
from app.api.auth import router as auth_router
from app.api import regions
from app.api.user import router as user_router
from app.api.team import router as team_router
from app.api.shipment import router as shipment_router
from app.api.mypage import router as mypage_router
from app.api.upload import router as upload_router

app = FastAPI()



app.include_router(auth_router)
app.include_router(user_router)
app.include_router(team_router)
app.include_router(shipment_router)
app.include_router(mypage_router)
app.include_router(upload_router)



def custom_openapi():
    if app.openapi_schema:
        return app.openapi_schema
    openapi_schema = get_openapi(
        title="ModooBox API",
        version="1.0.0",
        description="JWT Auth 포함된 카카오 로그인 백엔드",
        routes=app.routes,
    )
    openapi_schema["components"]["securitySchemes"] = {
        "BearerAuth": {
            "type": "http",
            "scheme": "bearer",
            "bearerFormat": "JWT"
        }
    }
    for path in openapi_schema["paths"].values():
        for operation in path.values():
            operation["security"] = [{"BearerAuth": []}]
    app.openapi_schema = openapi_schema
    return app.openapi_schema

app.openapi = custom_openapi
app.include_router(regions.router)


