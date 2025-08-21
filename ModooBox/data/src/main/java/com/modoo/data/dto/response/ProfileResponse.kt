package com.modoo.data.dto.response

import com.modoo.domain.model.Profile
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ProfileResponse(
    @SerialName("nickname") val nickname: String,
    @SerialName("profile_image_url") val profile_image_url: String,
    @SerialName("total_payback") val total_payback: Int,
    @SerialName("success_team_count") val success_team_count: Int,
    @SerialName("joined_team_count") val joined_team_count: Int,
) {
    fun toProfile() = Profile(
        nickname = nickname,
        profile_image_url = profile_image_url,
        total_payback = total_payback,
        success_team_count = success_team_count,
        joined_team_count = joined_team_count
    )
}