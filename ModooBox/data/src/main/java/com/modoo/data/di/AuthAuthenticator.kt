package com.modoo.data.di

import com.modoo.data.datasource.local.TokenLocalDataSource
import com.modoo.data.datasource.remote.ReissueTokenApi
import com.modoo.data.dto.request.RefreshRequest
import kotlinx.coroutines.runBlocking
import okhttp3.Authenticator
import okhttp3.Request
import okhttp3.Response
import okhttp3.Route
import javax.inject.Inject

class AuthAuthenticator @Inject constructor(
    private val tokenLocalDataSource: TokenLocalDataSource,
    private val reissueTokenApi: ReissueTokenApi
) : Authenticator {

    override fun authenticate(route: Route?, response: Response): Request? {
        if (responseCount(response) >= 2) return null // 무한 루프 방지

        val refreshToken = runBlocking { tokenLocalDataSource.getRefreshToken() } ?: return null

        return try {
            val newAccessToken = runBlocking {
                val response = reissueTokenApi.postRefresh(RefreshRequest(refreshToken))
                response.accessToken ?: return@runBlocking null
            } ?: return null

            runBlocking {
                tokenLocalDataSource.saveTokens(newAccessToken, refreshToken)
            }

            response.request.newBuilder()
                .header("Authorization", "Bearer $newAccessToken")
                .build()

        } catch (e: Exception) {
            null // 재발급 실패
        }
    }


    private fun responseCount(response: Response): Int {
        var count = 1
        var prior = response.priorResponse
        while (prior != null) {
            count++
            prior = prior.priorResponse
        }
        return count
    }
}

