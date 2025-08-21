package com.modoo.data.dto.response

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class PaybackResponse(
    @SerialName("total_payback") val totalPayback: Int
)
