package com.modoo.data.dto.response

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class CreateTeamResponse(
    @SerialName("team_id") val teamId: Int,
    @SerialName("is_created") val isCreated: Boolean,
    @SerialName("scheduled_at") val scheduledAt: String? = null,
    @SerialName("message") val message: String,
)