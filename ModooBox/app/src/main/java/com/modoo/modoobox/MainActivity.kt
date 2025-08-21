package com.modoo.modoobox

import android.content.Context
import android.content.pm.PackageManager
import android.os.Bundle
import android.util.Base64
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier
import androidx.lifecycle.lifecycleScope
import androidx.navigation.compose.rememberNavController
import com.google.firebase.FirebaseApp
import com.google.firebase.messaging.FirebaseMessaging
import com.modoo.data.datasource.remote.UserRemoteDataSource
import com.modoo.modoobox.core.designsystem.theme.ModooTheme
import com.modoo.modoobox.navigation.ModooNavigation
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import java.security.MessageDigest
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    @Inject
    lateinit var userRemoteDataSource: UserRemoteDataSource

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        FirebaseApp.initializeApp(this)
        enableEdgeToEdge()
        setContent {
            ModooTheme {
                ModooNavigation(
                    modifier = Modifier.fillMaxSize(),
                    navController = rememberNavController(),
                )
            }
        }

        FirebaseMessaging.getInstance().token
            .addOnSuccessListener { token ->
                Log.d("FCM", "FCM 토큰: $token")

                lifecycleScope.launch {
                    val result = userRemoteDataSource.saveDeviceToken(token)
                    if (result.isSuccess) {
                        Log.d("FCM", "서버에 저장 성공")
                    } else {
                        Log.e("FCM", "서버 전송 실패: ${result.exceptionOrNull()?.message}")
                    }
                }
            }
    }
}