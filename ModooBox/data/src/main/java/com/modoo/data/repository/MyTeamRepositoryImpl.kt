package com.modoo.data.repository

import com.modoo.data.datasource.remote.MyTeamRemoteDataSource
import com.modoo.data.dto.response.toDomain
import com.modoo.domain.model.JoinedTeam
import com.modoo.domain.model.LikedTeam
import com.modoo.domain.repository.MyTeamRepository
import javax.inject.Inject

class MyTeamRepositoryImpl @Inject constructor(
    private val myTeamRemoteDataSource: MyTeamRemoteDataSource
) : MyTeamRepository {
    override suspend fun fetchMyTeams(): Result<Pair<List<JoinedTeam>, List<LikedTeam>>> {
        return runCatching {
            myTeamRemoteDataSource.fetchMyTeams().toDomain()
        }
    }
}