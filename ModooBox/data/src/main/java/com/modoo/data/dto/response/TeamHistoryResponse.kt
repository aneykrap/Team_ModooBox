package com.modoo.data.dto.response

import com.modoo.domain.model.TeamHistoryItem
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

@Serializable
data class TeamHistoryListResponse(
    @SerialName("participated_teams") val participatedTeams: List<TeamHistoryResponse>
)

@Serializable
data class TeamHistoryResponse(
    @SerialName("team_id") val teamId: Int,
    @SerialName("team_name") val teamName: String,
    @SerialName("region_name") val regionName: String,
    @SerialName("joined_at") val joinedAt: String,
    @SerialName("is_success") val isSuccess: Boolean,
    @SerialName("payback_received") val paybackReceived: Int
) {
    fun toTeamHistoryItem() = TeamHistoryItem(
        teamId = teamId,
        teamAddress = regionName,
        joinedDate = formatJoinedDate(joinedAt),
        currentPeople = if (isSuccess) 10 else 0, // 임시값. 서버에서 받아오게 수정 예정
        targetPeople = 10, // 임시값
        payback = paybackReceived
    )
}

fun formatJoinedDate(isoString: String): String {
    val dateTime = LocalDateTime.parse(isoString)
    val formatter = DateTimeFormatter.ofPattern("yyyy년 M월 d일")
    return dateTime.format(formatter)
}