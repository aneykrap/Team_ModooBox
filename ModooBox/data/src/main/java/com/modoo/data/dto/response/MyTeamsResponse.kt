package com.modoo.data.dto.response

import com.modoo.domain.model.JoinedTeam
import com.modoo.domain.model.LikedTeam
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class MyTeamsResponse(
    @SerialName("joined_teams") val joinedTeams: List<JoinedTeamInfo>,
    @SerialName("liked_teams") val likedTeams: List<LikedTeamInfo>
)

@Serializable
data class JoinedTeamInfo(
    @SerialName("team_id") val teamId: Int,
    @SerialName("region_name") val regionName: String,
    @SerialName("created_at") val createdAt: String,
    @SerialName("recruit_time") val recruitTime: Int,
    @SerialName("current_count") val currentCount: Int,
    @SerialName("max_capacity") val maxCapacity: Int,
)

@Serializable
data class LikedTeamInfo(
    @SerialName("team_id") val teamId: Int,
    @SerialName("region_name") val regionName: String,
    @SerialName("scheduled_at") val scheduledAt: String,
    @SerialName("liked_count") val likeCount: Int
)

fun MyTeamsResponse.toDomain(): Pair<List<JoinedTeam>, List<LikedTeam>> {
    return joinedTeams.map { it.toDomain() } to likedTeams.map { it.toDomain() }
}

fun JoinedTeamInfo.toDomain() = JoinedTeam(
    teamId = teamId,
    regionName = regionName,
    createdAt = createdAt,
    recruitTime = recruitTime,
    currentCount = currentCount,
    maxCapacity = maxCapacity
)

fun LikedTeamInfo.toDomain() = LikedTeam(
    teamId = teamId,
    regionName = regionName,
    scheduledAt = scheduledAt,
    likeCount = likeCount
)
