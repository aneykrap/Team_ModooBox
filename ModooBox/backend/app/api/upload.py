import boto3
from fastapi import APIRouter, Query, HTTPException
from app.core import config  # AWS 설정이 있는 파일
import uuid

router = APIRouter(prefix="/upload", tags=["Upload"])

s3_client = boto3.client(
    "s3",
    aws_access_key_id=config.AWS_ACCESS_KEY_ID,
    aws_secret_access_key=config.AWS_SECRET_ACCESS_KEY,
    region_name=config.AWS_REGION
)

@router.get("/presign")
def get_presigned_url(file_name: str = Query(...)):
    try:
        # ✅ 타입과 확장자 검증
        if not file_name or "." not in file_name:
            raise HTTPException(400, detail="올바른 파일명을 제공해야 합니다. 예: profile.jpg")

        file_ext = file_name.split(".")[-1]
        unique_name = f"{uuid.uuid4()}.{file_ext}"
        s3_key = f"profile/{unique_name}"

        # ✅ presigned URL 생성
        presigned_url = s3_client.generate_presigned_url(
            ClientMethod='put_object',
            Params={
                'Bucket': config.AWS_S3_BUCKET_NAME,
                'Key': s3_key,
                'ContentType': f'image/{file_ext}',  # 이미지 확장자 기반
            },
            ExpiresIn=300
        )

        image_url = f"https://{config.AWS_S3_BUCKET_NAME}.s3.{config.AWS_REGION}.amazonaws.com/{s3_key}"

        return {
            "presigned_url": presigned_url,
            "fileName": image_url  # → 이걸 profile_image_url로 저장
        }

    except Exception as e:
        raise HTTPException(status_code=500, detail=f"Presigned URL 생성 실패: {str(e)}")
    


@router.get("/extract-presign")
def get_presigned_url(file_name: str = Query(...)):
    try:
        # ✅ 타입과 확장자 검증
        if not file_name or "." not in file_name:
            raise HTTPException(400, detail="올바른 파일명을 제공해야 합니다. 예: profile.jpg")

        file_ext = file_name.split(".")[-1]
        unique_name = f"{uuid.uuid4()}.{file_ext}"
        s3_key = f"package/{unique_name}"

        # ✅ presigned URL 생성
        presigned_url = s3_client.generate_presigned_url(
            ClientMethod='put_object',
            Params={
                'Bucket': config.AWS_S3_BUCKET_NAME,
                'Key': s3_key,
                'ContentType': f'image/{file_ext}',  # 이미지 확장자 기반
            },
            ExpiresIn=300
        )

        image_url = f"https://{config.AWS_S3_BUCKET_NAME}.s3.{config.AWS_REGION}.amazonaws.com/{s3_key}"

        return {
            "presigned_url": presigned_url,
            "fileName": image_url  # → 이걸 profile_image_url로 저장
        }

    except Exception as e:
        raise HTTPException(status_code=500, detail=f"Presigned URL 생성 실패: {str(e)}")