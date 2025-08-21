package com.modoo.domain.model

import androidx.compose.runtime.Immutable

@Immutable
data class JoinedTeam(
    val teamId: Int,
    val regionName: String,
    val createdAt: String,
    val recruitTime: Int,
    val currentCount: Int,
    val maxCapacity: Int
)

@Immutable
data class LikedTeam(
    val teamId: Int,
    val regionName: String,
    val scheduledAt: String,
    val likeCount: Int
)
