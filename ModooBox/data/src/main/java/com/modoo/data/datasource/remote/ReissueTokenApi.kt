package com.modoo.data.datasource.remote

import com.modoo.data.dto.request.RefreshRequest
import com.modoo.data.dto.response.RefreshResponse
import retrofit2.http.Body
import retrofit2.http.POST

interface ReissueTokenApi {

    @POST("/auth/refresh")
    suspend fun postRefresh(
        @Body refreshRequest: RefreshRequest
    ) : RefreshResponse
}