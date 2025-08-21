package com.modoo.data.datasource.remote

import com.modoo.data.dto.request.UpdateInterestAreaRequest
import com.modoo.data.dto.request.UpdateProfileRequest
import com.modoo.data.dto.response.PresignedUrlResponse
import com.modoo.data.dto.response.ProfileResponse
import com.modoo.data.dto.response.TeamHistoryResponse
import com.modoo.domain.model.AreaInfo
import javax.inject.Inject

class ProfileRemoteDataSource @Inject constructor(
    private val profileApi: ProfileApi
) {
    suspend fun fetchProfile(): ProfileResponse {
        return profileApi.fetchProfile()
    }

    suspend fun fetchTeamHistory(): List<TeamHistoryResponse> {
        return profileApi.fetchTeamHistory().participatedTeams
    }

    suspend fun fetchPaybackHistory(): Int {
        return profileApi.fetchPaybackHistory().totalPayback
    }

    suspend fun getPresignedUrl(fileName: String): PresignedUrlResponse {
        return profileApi.getPresignedUrl(fileName)
    }

    suspend fun updateProfile(nickname: String, imageUrl: String): String {
        val request = UpdateProfileRequest(nickname, imageUrl)
        return profileApi.updateProfile(request).message
    }

    suspend fun fetchInterestAreas(): List<AreaInfo> {
        return profileApi.fetchUserInterestAreas().interests.map { it.toDomain() }
    }

    suspend fun updateUserInterestAreas(regionIds: List<Int>): String {
        return profileApi.updateUserInterestAreas(UpdateInterestAreaRequest(regionIds)).message
    }
}