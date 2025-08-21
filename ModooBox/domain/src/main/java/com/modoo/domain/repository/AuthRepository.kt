package com.modoo.domain.repository

import com.modoo.domain.model.AccessTokenResponse
import com.modoo.domain.model.LoginInfo

interface AuthRepository {
    suspend fun kakaoLogin(kakaoAccessToken: String): LoginInfo
    suspend fun refreshToken(refreshToken: String): AccessTokenResponse
}
