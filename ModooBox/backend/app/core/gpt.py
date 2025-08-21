from openai import OpenAI
import base64
from dotenv import load_dotenv
import os

load_dotenv()
OpenAI.api_key = os.getenv("OPENAI_API_KEY")
client = OpenAI()

def encode_image_to_base64(file):
    return base64.b64encode(file.read()).decode('utf-8')

async def extract_shipping_info_from_image(file):
    base64_image = encode_image_to_base64(file)

    prompt = """
    이 택배 송장 이미지에서 다음 정보를 추출해줘. JSON 형태로 답해줘.

    - 주문번호 (order_number)
    - 배송 주소 (shipping_address)
    - 보낸 날짜 (shipped_date, 형식: YYYY-MM-DD)

    JSON 예시:
    {
        "order_number": "5031036032587",
        "shipping_address": "전라북도 해남군 화산면",
        "shipped_date": "2025-05-08"
    }

    코드블록 없이 오직 순수 JSON 문자열로만 출력해줘.
    """

    response = client.chat.completions.create(
        model="gpt-4.1-mini",
        messages=[
            {
                "role": "user",
                "content": [
                    {"type": "text", "text": prompt},
                    {
                        "type": "image_url",
                        "image_url": {
                            "url": f"data:image/png;base64,{base64_image}"
                        }
                    }
                ]
            }
        ],
        max_tokens=500
    )

    text = response.choices[0].message.content
    cleaned  = text.strip().removeprefix("```json").removesuffix("```").strip()
    print(cleaned)
    try:
        import json
        return json.loads(cleaned)
    except:
        raise ValueError("GPT 응답 파싱 실패")
