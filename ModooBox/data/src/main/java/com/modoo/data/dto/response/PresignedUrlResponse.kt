package com.modoo.data.dto.response

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class PresignedUrlResponse(
    @SerialName("presigned_url") val presignedUrl: String,
    @SerialName("fileName") val fileName: String
)