package com.modoo.data.dto.response

import com.modoo.domain.model.TeamCard
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class InterestRegionListResponse(
    @SerialName("regions") val regions: List<InterestRegionResponse>
)

@Serializable
data class InterestRegionResponse(
    @SerialName("region_id") val regionId: Int,
    @SerialName("region_name") val regionName: String,
    @SerialName("teams") val teams: List<TeamCardResponse>
)

@Serializable
data class TeamCardResponse(
    @SerialName("id") val id: Int,
    @SerialName("isOpened") val isOpened: Boolean,
    @SerialName("location") val location: String,
    @SerialName("createdAt") val createdAt: String? = null,
    @SerialName("recruitTime") val recruitTime: Int? = null,
    @SerialName("expectedOpenTime") val expectedOpenTime: String? = null,
    @SerialName("currentPeople") val currentPeople: Int,
    @SerialName("targetPeople") val targetPeople: Int,
    @SerialName("favoriteCount") val favoriteCount: Int? = null,
    @SerialName("isFavorite") val isFavorite: Boolean
) {
    fun toDomain(): TeamCard {
        return TeamCard(
            id = id,
            isOpened = isOpened,
            location = location,
            createdAt = createdAt,
            recruitTime = recruitTime,
            expectedOpenTime = expectedOpenTime?.let { formatExpectedTime(it) },
            currentPeople = currentPeople,
            targetPeople = targetPeople,
            favoriteCount = favoriteCount,
            isFavorite = isFavorite
        )
    }

    private fun formatExpectedTime(iso: String): String {
        // 예: 2025-05-14T12:00:00 -> "25/05/14 오후 12시"
        return "25/05/14 오후 12시" // TODO: 실제 포맷팅 로직으로 교체
    }
}