package com.modoo.data.datasource.remote

import com.modoo.data.dto.response.MyTeamsResponse
import com.modoo.data.remote.MyTeamApi
import javax.inject.Inject

class MyTeamRemoteDataSource @Inject constructor(
    private val myTeamApi: MyTeamApi
) {
    suspend fun fetchMyTeams(): MyTeamsResponse {
        return myTeamApi.fetchMyTeamList()
    }
}
