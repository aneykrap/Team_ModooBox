package com.modoo.data.dto.request

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class CreateTeamRequest(
    @SerialName("region_id") val regionId: Int,
    @SerialName("is_immediate") val isImmediate: Boolean,
    @SerialName("scheduled_at") val scheduledAt: String? = null
)