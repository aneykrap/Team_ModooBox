package com.modoo.domain.model

import androidx.compose.runtime.Immutable

@Immutable
data class TeamInfo (
    val team_id: Int,
    val team_name: String,
    val region_name: String,
    val joined_at: String,
    val is_success: Boolean,
    val payback_received: Int,
)