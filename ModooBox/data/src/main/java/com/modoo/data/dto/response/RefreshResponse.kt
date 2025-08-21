package com.modoo.data.dto.response

import com.modoo.domain.model.RefreshToken
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class RefreshResponse(
    @SerialName("access_token") val accessToken: String,
    @SerialName("refresh_token") val refreshToken: String,  // ✅ 추가
    @SerialName("message") val message: String
) {
    fun toRefreshToken() = RefreshToken(
        accessToken = accessToken,
        refreshToken = refreshToken
    )
}
