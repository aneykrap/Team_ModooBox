package com.modoo.data.dto.response

import com.modoo.domain.model.LoginInfo
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

fun LoginResponse.toDomain(): LoginInfo {
    return LoginInfo(
        userId = this.userId,
        nickname = this.nickname,
        accessToken = this.accessToken,
        refreshToken = this.refreshToken,
        hasInterestRegion = this.hasInterestRegion,
        message = this.message
        )
}

@Serializable
data class LoginResponse(
    @SerialName("user_id") val userId: Int,
    @SerialName("nickname") val nickname: String,
    @SerialName("access_token") val accessToken: String,
    @SerialName("refresh_token") val refreshToken: String,
    @SerialName("has_interest_region") val hasInterestRegion: Boolean,
    @SerialName("message") val message: String
)


