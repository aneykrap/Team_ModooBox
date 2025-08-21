package com.modoo.domain.model

import androidx.compose.runtime.Immutable

@Immutable
data class TeamCard(
    val id: Int,
    val isOpened: Boolean,
    val location: String,
    val createdAt: String? = null,
    val recruitTime: Int? = null,
    val expectedOpenTime: String? = null,
    val currentPeople: Int,
    val targetPeople: Int,
    val favoriteCount: Int?,
    val isFavorite: Boolean
)
