package com.modoo.domain.model

import androidx.compose.runtime.Immutable

@Immutable
data class TeamHistoryItem(
    val teamId: Int,
    val teamAddress: String,
    val joinedDate: String,
    val currentPeople: Int,
    val targetPeople: Int,
    val payback: Int? = 0
)