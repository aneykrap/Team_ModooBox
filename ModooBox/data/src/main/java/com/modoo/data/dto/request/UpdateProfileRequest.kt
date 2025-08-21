package com.modoo.data.dto.request

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class UpdateProfileRequest(
    @SerialName("nickname") val nickname: String,
    @SerialName("profile_image_url") val profileImageUrl: String
)