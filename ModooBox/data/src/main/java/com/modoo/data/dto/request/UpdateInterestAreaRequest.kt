package com.modoo.data.dto.request

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class UpdateInterestAreaRequest(
    @SerialName("region_ids") val regionIds: List<Int>
)