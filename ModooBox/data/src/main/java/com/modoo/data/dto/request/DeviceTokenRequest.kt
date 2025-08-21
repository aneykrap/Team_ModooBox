package com.modoo.data.dto.request

import kotlinx.serialization.Serializable

@Serializable
data class DeviceTokenRequest(
    val token: String
)

