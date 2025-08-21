package com.modoo.domain.model

import androidx.compose.runtime.Immutable

@Immutable
data class AreaInfo (
    val region_id: Int,
    val region_name: String,
)