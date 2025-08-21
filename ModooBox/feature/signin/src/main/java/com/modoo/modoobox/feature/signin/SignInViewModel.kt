package com.modoo.modoobox.feature.signin

import android.content.Context
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kakao.sdk.auth.model.OAuthToken
import com.kakao.sdk.user.UserApiClient
import com.modoo.data.datasource.local.TokenLocalDataSource
import com.modoo.domain.repository.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SignInViewModel @Inject constructor(
    private val authRepository: AuthRepository,
    private val tokenLocalDataSource: TokenLocalDataSource
) : ViewModel() {

    private val _loginState = MutableStateFlow<LoginState>(LoginState.Idle)
    val loginState: StateFlow<LoginState> = _loginState.asStateFlow()

    fun loginWithKakao(context: Context) {
        val callback: (OAuthToken?, Throwable?) -> Unit = { token, error ->
            if (error != null) {
                Log.e("KakaoLogin", "카카오 로그인 실패: ${error.message}")
            } else if (token != null) {
                Log.d("KakaoLogin", "카카오 로그인 성공 - AccessToken: ${token.accessToken}")

                sendTokenToServer(token.accessToken)
            }
        }

        if (UserApiClient.instance.isKakaoTalkLoginAvailable(context)) {
            UserApiClient.instance.loginWithKakaoTalk(context, callback = callback)
        } else {
            UserApiClient.instance.loginWithKakaoAccount(context, callback = callback)
        }
    }


    private fun sendTokenToServer(kakaoAccessToken: String) {
        viewModelScope.launch {

            try {
                val result = authRepository.kakaoLogin(kakaoAccessToken)
                Log.d("로그인", result.message)

                tokenLocalDataSource.saveTokens(
                    accessToken = result.accessToken,
                    refreshToken = result.refreshToken
                )

                tokenLocalDataSource.saveHasInterestRegion(result.hasInterestRegion)

                _loginState.value = if (result.hasInterestRegion) {
                    LoginState.SuccessGoMain
                } else {
                    LoginState.SuccessGoOnboarding
                }
            } catch (e: Exception) {
                _loginState.value = LoginState.Error("서버 로그인 실패: ${e.message}")
            }
        }
    }
}

sealed interface LoginState {
    object Idle : LoginState
    object Loading : LoginState
    object SuccessGoMain : LoginState
    object SuccessGoOnboarding : LoginState
    data class Error(val message: String) : LoginState
}
