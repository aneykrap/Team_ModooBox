package com.modoo.data.remote

import com.modoo.data.dto.request.DeviceTokenRequest
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface UserApi {
    @POST("/user/device-token")
    suspend fun saveDeviceToken(
        @Body request: DeviceTokenRequest
    ): Response<Unit>
}
