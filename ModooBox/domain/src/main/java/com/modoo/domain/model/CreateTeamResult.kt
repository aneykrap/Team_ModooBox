package com.modoo.domain.model

data class CreateTeamResult(
    val teamId: Int,
    val isCreated: Boolean,
    val scheduledAt: String?,
    val message: String
)