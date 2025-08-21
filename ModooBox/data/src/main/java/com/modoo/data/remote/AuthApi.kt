package com.modoo.data.remote

import com.modoo.data.dto.request.KakaoLoginRequest
import com.modoo.data.dto.response.LoginResponse
import com.modoo.data.dto.response.AccessTokenResponse
import retrofit2.http.Body
import retrofit2.http.Header
import retrofit2.http.POST

interface AuthApi {
    @POST("/auth/kakao/app-login")
    suspend fun kakaoLogin(@Body request: KakaoLoginRequest): LoginResponse

    @POST("/auth/refresh")
    suspend fun refreshAccessToken(
        @Header("Authorization") refreshToken: String
    ): AccessTokenResponse

}

