package com.modoo.data.datasource.local

import android.content.Context
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKey
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.withContext
import javax.inject.Inject
import kotlinx.coroutines.Dispatchers

class TokenLocalDataSource @Inject constructor(
    @ApplicationContext context: Context
) {
    private val sharedPreferences = EncryptedSharedPreferences.create(
        context,
        PREF_FILENAME,
        MasterKey.Builder(context)
            .setKeyScheme(MasterKey.KeyScheme.AES256_GCM)
            .build(),
        EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
        EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
    )

    private val ioDispatcher = Dispatchers.IO

    suspend fun saveTokens(accessToken: String, refreshToken: String) = withContext(ioDispatcher) {
        sharedPreferences.edit().apply {
            putString(KEY_ACCESS_TOKEN, accessToken)
            putString(KEY_REFRESH_TOKEN, refreshToken)
        }.apply()
    }


    suspend fun saveHasInterestRegion(flag: Boolean) = withContext(ioDispatcher) {
        sharedPreferences.edit().putBoolean(KEY_HAS_INTEREST_REGION, flag).apply()
    }

    suspend fun getAccessToken(): String? = withContext(ioDispatcher) {
        sharedPreferences.getString(KEY_ACCESS_TOKEN, null)
    }

    suspend fun getRefreshToken(): String? = withContext(ioDispatcher) {
        sharedPreferences.getString(KEY_REFRESH_TOKEN, null)
    }

    suspend fun getHasInterestRegion(): Boolean = withContext(ioDispatcher) {
        sharedPreferences.getBoolean(KEY_HAS_INTEREST_REGION, false)
    }

    suspend fun clearTokens() = withContext(ioDispatcher) {
        sharedPreferences.edit().clear().apply()
    }

    companion object {
        private const val PREF_FILENAME = "token_prefs"
        private const val KEY_ACCESS_TOKEN = "access_token"
        private const val KEY_REFRESH_TOKEN = "refresh_token"
        private const val KEY_HAS_INTEREST_REGION = "has_interest_region"
    }
}
