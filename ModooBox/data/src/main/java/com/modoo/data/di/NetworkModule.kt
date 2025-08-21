package com.modoo.data.di

import android.content.Context
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import javax.inject.Singleton
import com.modoo.data.BuildConfig
import com.modoo.data.datasource.local.TokenLocalDataSource
import com.modoo.data.datasource.remote.ReissueTokenApi
import com.modoo.data.error.NetworkErrorResponse
import com.modoo.data.error.RemoteError
import com.modoo.modoobox.core.common.Auth
import com.modoo.modoobox.core.common.NoAuth
import com.modoo.modoobox.core.common.Raw
import com.modoo.modoobox.core.common.ResponseInterceptor
import com.modoo.modoobox.core.common.TokenInterceptor
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.runBlocking
import kotlinx.serialization.json.Json
import okhttp3.Authenticator
import okhttp3.Interceptor
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.Request
import okhttp3.logging.HttpLoggingInterceptor
import java.util.concurrent.TimeUnit

@Module
@InstallIn(SingletonComponent::class)
internal object NetworkModule {

    @Auth
    @Singleton
    @Provides
    fun provideAuthClient(
        @ResponseInterceptor responseInterceptor: Interceptor,
        @TokenInterceptor authInterceptor: Interceptor,
        refreshAuthenticator: Authenticator,
    ): OkHttpClient {
        return OkHttpClient.Builder()
            .connectTimeout(30, TimeUnit.SECONDS)
            .readTimeout(30, TimeUnit.SECONDS)
            .writeTimeout(30, TimeUnit.SECONDS)
            .apply {
                if (BuildConfig.DEBUG) {
                    addInterceptor(HttpLoggingInterceptor().apply {
                        level = HttpLoggingInterceptor.Level.BODY
                    })
                }
            }
            .addInterceptor(responseInterceptor)
            .addInterceptor(authInterceptor)
            .authenticator(refreshAuthenticator)
            .build()
    }

    @Auth
    @Singleton
    @Provides
    fun provideRetrofit(
        @Auth client: OkHttpClient
    ): Retrofit {
        val json = Json {
            ignoreUnknownKeys = true
        }
        return Retrofit.Builder()
            .baseUrl(BuildConfig.BASE_URL)
            .client(client)
            .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
            .build()
    }

    @NoAuth
    @Provides
    @Singleton
    fun provideNoAuthRetrofit(): Retrofit {
        val json = Json { ignoreUnknownKeys = true }

        return Retrofit.Builder()
            .baseUrl(BuildConfig.BASE_URL)
            .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
            .build()
    }


    @Provides
    @Singleton
    fun provideReissueTokenApi(@NoAuth retrofit: Retrofit): ReissueTokenApi {
        return retrofit.create(ReissueTokenApi::class.java)
    }

    @TokenInterceptor
    @Provides
    @Singleton
    fun provideAuthInterceptor(
        tokenLocalDataSource: TokenLocalDataSource,
    ): Interceptor {
        return Interceptor { chain: Interceptor.Chain ->
            runBlocking {
                val accessToken = tokenLocalDataSource.getAccessToken() ?: ""
                val newRequest: Request = chain.request().newBuilder()
                    .addHeader("Authorization", "Bearer $accessToken")
                    .addHeader("Accept", "application/json")
                    .addHeader("Content-Type", "application/json")
                    .build()
                chain.proceed(newRequest)
            }
        }
    }

    @Provides
    @Singleton
    fun provideRefreshInterceptor(
        @ApplicationContext context: Context,
        tokenLocalDataSource: TokenLocalDataSource,
        reissueTokenApi: ReissueTokenApi
    ): Authenticator = AuthAuthenticator(tokenLocalDataSource, reissueTokenApi)

    @ResponseInterceptor
    @Singleton
    @Provides
    fun providesResponseInterceptor() : Interceptor {
        return Interceptor { chain: Interceptor.Chain ->
            val response = chain.proceed(chain.request())

            if (response.isSuccessful.not()) {
                val errorBody = response.body?.string()
                val errorResponse = try {
                    errorBody?.let {
                        Json.decodeFromString<NetworkErrorResponse>(it)
                    }
                } catch (e: Exception) {
                    null
                }

                throw RemoteError(
                    statusCode = response.code,
                    errorCode = errorResponse?.code ?: 0,
                    message = errorResponse?.message ?: response.message,
                    httpErrorMessage = when(response.code) {
                        400 -> "Bad Request: 잘못된 요청입니다."
                        401 -> "Unauthorized: 인증되지 않은 사용자입니다."
                        403 -> "Forbidden: 접근 권한이 없습니다."
                        404 -> "Not Found: 요청한 리소스를 찾을 수 없습니다."
                        in 500 until 600 -> "Internal Server Error: 서버 내부 오류입니다."
                        else -> "Unknown Error: 알 수 없는 오류입니다."
                    },
                )
            }
            response
        }
    }

    @Raw
    @Provides
    @Singleton
    fun provideRawOkHttpClient(
        @TokenInterceptor authInterceptor: Interceptor
    ): OkHttpClient {
        return OkHttpClient.Builder()
            .connectTimeout(30, TimeUnit.SECONDS)
            .readTimeout(30, TimeUnit.SECONDS)
            .writeTimeout(30, TimeUnit.SECONDS)
            .apply {
                if (BuildConfig.DEBUG) {
                    addInterceptor(HttpLoggingInterceptor().apply {
                        level = HttpLoggingInterceptor.Level.BODY
                    })
                }
            }
            .addInterceptor(authInterceptor)
            .build()
    }


    @Raw
    @Provides
    @Singleton
    fun provideRawRetrofit(
        @Raw rawClient: OkHttpClient
    ): Retrofit {
        val json = Json { ignoreUnknownKeys = true }

        return Retrofit.Builder()
            .baseUrl(BuildConfig.BASE_URL)
            .client(rawClient)  // ❗ No response interceptor here
            .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
            .build()
    }
}


