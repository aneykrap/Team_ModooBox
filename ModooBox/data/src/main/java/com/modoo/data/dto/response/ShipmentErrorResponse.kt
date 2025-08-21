package com.modoo.data.dto.response

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ShipmentErrorWrapper(
    @SerialName("detail") val detail: ShipmentErrorDetail
)

@Serializable
data class ShipmentErrorDetail(
    @SerialName("code") val code: String,
    @SerialName("message") val message: String
)

