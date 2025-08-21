package com.modoo.data.datasource.remote

import com.modoo.data.dto.request.DeviceTokenRequest
import com.modoo.data.remote.UserApi
import javax.inject.Inject

class UserRemoteDataSource @Inject constructor(
    private val userApi: UserApi
) {
    suspend fun saveDeviceToken(token: String): Result<Unit> {
        return try {
            val response = userApi.saveDeviceToken(DeviceTokenRequest(token))
            if (response.isSuccessful) Result.success(Unit)
            else Result.failure(Exception("서버 응답 실패: ${response.code()}"))
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
