package com.modoo.data.repository

import android.util.Log
import com.modoo.data.datasource.remote.ProfileRemoteDataSource
import com.modoo.data.dto.response.PresignedUrlResponse
import com.modoo.data.error.runCatchingWith
import com.modoo.domain.model.AreaInfo
import com.modoo.domain.model.Profile
import com.modoo.domain.model.TeamHistoryItem
import com.modoo.domain.repository.ProfileRepository
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.asRequestBody
import okhttp3.RequestBody.Companion.toRequestBody
import java.io.File
import java.io.IOException
import javax.inject.Inject

class ProfileRepositoryImpl @Inject constructor(
    private val profileRemoteDataSource: ProfileRemoteDataSource
) : ProfileRepository {
    override suspend fun fetchProfile(): Result<Profile> {
        return runCatchingWith() {
            profileRemoteDataSource.fetchProfile().toProfile()
        }
    }

    override suspend fun fetchTeamHistory(): Result<List<TeamHistoryItem>> {
        return runCatchingWith {
            profileRemoteDataSource.fetchTeamHistory().map { it.toTeamHistoryItem() }
        }
    }

    override suspend fun fetchPaybackHistory(): Result<Int> {
        return runCatchingWith {
            profileRemoteDataSource.fetchPaybackHistory()
        }
    }

    override suspend fun getPresignedUrl(fileName: String): Result<String> {
        return runCatching {
            val response = profileRemoteDataSource.getPresignedUrl(fileName)
            response.presignedUrl
        }
    }

    override suspend fun uploadImageToS3(presignedUrl: String, file: File): Result<Unit> {
        return runCatching {
            val client = OkHttpClient()

            // 1. 파일을 바이트 배열로 읽어옴
            val byteArray = file.readBytes()

            // 2. 확장자에서 MIME 타입 결정 (기본값은 image/jpeg)
            val mimeType = when (file.extension.lowercase()) {
                "png" -> "image/png"
                "jpg", "jpeg" -> "image/jpeg"
                else -> "image/jpeg"
            }

            // 3. RequestBody 생성
            val requestBody = byteArray.toRequestBody(mimeType.toMediaTypeOrNull())

            // 4. 요청 생성
            val request = Request.Builder()
                .url(presignedUrl)
                .addHeader("Content-Type", mimeType)
                .put(requestBody)
                .build()

            // 5. 요청 실행
            val response = client.newCall(request).execute()
            if (!response.isSuccessful) {
                throw IOException("S3 upload failed with code ${response.code}, body: ${response.body?.string()}")
            }
        }
    }


    override suspend fun updateProfile(nickname: String, imageUrl: String): Result<String> {
        return runCatching {
            profileRemoteDataSource.updateProfile(nickname, imageUrl)
        }
    }

    override suspend fun fetchInterestArea(): Result<List<AreaInfo>> {
        return runCatching {
            profileRemoteDataSource.fetchInterestAreas()
        }
    }

    override suspend fun updateUserInterestAreas(regionIds: List<Int>): Result<String> {
        return runCatching {
            profileRemoteDataSource.updateUserInterestAreas(regionIds)
        }
    }
}