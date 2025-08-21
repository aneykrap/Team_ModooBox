package com.modoo.domain.model

import androidx.compose.runtime.Immutable

@Immutable
data class TeamDetailInfo(
    val teamId: Int,
    val regionName: String,
    val currentCount: Int,
    val maxCapacity: Int,
    val createdAt: String,
    val maxRecruitTime: Int,
    val avgDeliveryDays: Float,
    val expectedDays: Float,
    val userState: String,
    val teamState: String,
    val deliverySteps: List<DeliveryStep>
)

data class DeliveryStep(
    val threshold: Int,
    val expectedDays: Float
)
