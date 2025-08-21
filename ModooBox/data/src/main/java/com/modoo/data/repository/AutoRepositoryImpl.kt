package com.modoo.data.repository

import com.modoo.data.dto.request.KakaoLoginRequest
import com.modoo.data.dto.response.toDomain
import com.modoo.data.remote.AuthApi
import com.modoo.domain.model.AccessTokenResponse
import com.modoo.domain.model.LoginInfo
import com.modoo.domain.repository.AuthRepository
import javax.inject.Inject

class AuthRepositoryImpl @Inject constructor(
    private val authApi: AuthApi
) : AuthRepository {

    override suspend fun kakaoLogin(kakaoAccessToken: String): LoginInfo {
        val request = KakaoLoginRequest(kakaoAccessToken)
        return authApi.kakaoLogin(request).toDomain()
    }

    override suspend fun refreshToken(refreshToken: String): AccessTokenResponse {
        return authApi.refreshAccessToken("Bearer $refreshToken").toDomain()
    }
}
