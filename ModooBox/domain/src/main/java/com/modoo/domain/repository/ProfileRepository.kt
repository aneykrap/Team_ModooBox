package com.modoo.domain.repository

import com.modoo.domain.model.Profile
import com.modoo.domain.model.AreaInfo
import com.modoo.domain.model.TeamHistoryItem
import java.io.File

interface ProfileRepository {
    suspend fun fetchProfile(): Result<Profile>
    suspend fun fetchTeamHistory(): Result<List<TeamHistoryItem>>
    suspend fun fetchPaybackHistory(): Result<Int>

    suspend fun getPresignedUrl(fileName: String): Result<String>
    suspend fun uploadImageToS3(presignedUrl: String, file: File): Result<Unit>
    suspend fun updateProfile(nickname: String, imageUrl: String): Result<String>

    suspend fun fetchInterestArea(): Result<List<AreaInfo>>
    suspend fun updateUserInterestAreas(regionIds: List<Int>): Result<String>
}