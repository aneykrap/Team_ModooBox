package com.modoo.domain.model

data class CreateTeamInfo(
    val regionId: Int,
    val isImmediate: Boolean,
    val scheduledAt: String? = null
)