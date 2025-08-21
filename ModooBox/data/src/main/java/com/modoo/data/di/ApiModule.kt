package com.modoo.data.di

import com.modoo.data.datasource.remote.ProfileApi
import com.modoo.data.remote.MyTeamApi
import com.modoo.data.remote.RawResponseApi
import com.modoo.data.remote.TeamListApi
import com.modoo.data.remote.UserApi
import com.modoo.modoobox.core.common.Auth
import com.modoo.modoobox.core.common.Raw
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
internal object ApiModule {

    @Singleton
    @Provides
    fun providesProfileApi(
        @Auth retrofit: Retrofit
    ): ProfileApi {
        return retrofit.create(ProfileApi::class.java)
    }

    @Singleton
    @Provides
    fun providesTeamListApi(
        @Auth retrofit: Retrofit
    ): TeamListApi {
        return retrofit.create(TeamListApi::class.java)
    }

    @Singleton
    @Provides
    fun providesUserApi(
        @Auth retrofit: Retrofit
    ): UserApi {
        return retrofit.create(UserApi::class.java)
    }

    @Singleton
    @Provides
    fun providesMyTeamApi(
        @Auth retrofit: Retrofit
    ): MyTeamApi {
        return retrofit.create(MyTeamApi::class.java)
    }

    @Singleton
    @Provides
    fun providesRawResponseApi(
        @Raw retrofit: Retrofit
    ): RawResponseApi {
        return retrofit.create(RawResponseApi::class.java)
    }
}