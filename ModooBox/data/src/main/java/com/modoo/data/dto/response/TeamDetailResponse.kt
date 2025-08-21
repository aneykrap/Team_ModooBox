package com.modoo.data.dto.response

import com.modoo.domain.model.TeamDetailInfo
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class TeamDetailResponse(
    @SerialName("team_id") val teamId: Int,
    @SerialName("region_name") val regionName: String,
    @SerialName("current_count") val currentCount: Int,
    @SerialName("max_capacity") val maxCapacity: Int,
    @SerialName("created_at") val createdAt: String,
    @SerialName("max_recruit_time") val maxRecruitTime: Int,
    @SerialName("avg_delivery_days") val avgDeliveryDays: Float,
    @SerialName("user_state") val userState: String,
    @SerialName("team_state") val teamState: String,
    @SerialName("delivery_steps") val deliverySteps: List<DeliveryStep>
)

@Serializable
data class DeliveryStep(
    @SerialName("threshold") val threshold: Int,
    @SerialName("expected_days") val expectedDays: Float
)

fun TeamDetailResponse.toDomain(): TeamDetailInfo {
    val convertedSteps = deliverySteps.map {
        com.modoo.domain.model.DeliveryStep(
            threshold = it.threshold,
            expectedDays = it.expectedDays
        )
    }

    val expected = convertedSteps.lastOrNull { currentCount >= it.threshold }?.expectedDays ?: 0f

    return TeamDetailInfo(
        teamId = teamId,
        regionName = regionName,
        currentCount = currentCount,
        maxCapacity = maxCapacity,
        createdAt = createdAt,
        maxRecruitTime = maxRecruitTime,
        avgDeliveryDays = avgDeliveryDays,
        expectedDays = expected,
        userState = userState,
        teamState = teamState,
        deliverySteps = convertedSteps
    )
}

