package com.modoo.data.dto.request

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class KakaoLoginRequest(
    @SerialName("kakao_access_token") val kakaoAccessToken: String
)
