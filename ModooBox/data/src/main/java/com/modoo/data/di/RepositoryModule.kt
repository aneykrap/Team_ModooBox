package com.modoo.data.di

import com.modoo.data.repository.MyTeamRepositoryImpl
import com.modoo.data.repository.ProfileRepositoryImpl
import com.modoo.data.repository.TeamListRepositoryImpl
import com.modoo.domain.repository.MyTeamRepository
import com.modoo.domain.repository.ProfileRepository
import com.modoo.domain.repository.TeamListRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
internal abstract class RepositoryModule {

    @Singleton
    @Binds
    abstract fun bindsProfileRepository(
        impl: ProfileRepositoryImpl
    ): ProfileRepository

    @Singleton
    @Binds
    abstract fun bindsTeamListRepository(
        impl: TeamListRepositoryImpl
    ): TeamListRepository

    @Singleton
    @Binds
    abstract fun bindsMyTeamRepository(
        impl: MyTeamRepositoryImpl
    ): MyTeamRepository


}