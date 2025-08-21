package com.modoo.data.dto.response

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class UpdateInterestAreaResponse(
    @SerialName("message") val message: String,
    @SerialName("added") val added: List<Int>,
    @SerialName("removed") val removed: List<Int>,
    @SerialName("current_total") val currentTotal: Int
)