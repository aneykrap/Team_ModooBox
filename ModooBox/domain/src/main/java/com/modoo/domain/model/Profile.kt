package com.modoo.domain.model

import androidx.compose.runtime.Immutable

@Immutable
data class Profile (
    val nickname: String,
    val profile_image_url: String,
    val total_payback: Int,
    val success_team_count: Int,
    val joined_team_count: Int,
)