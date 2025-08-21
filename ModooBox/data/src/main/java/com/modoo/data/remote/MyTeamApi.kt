package com.modoo.data.remote

import com.modoo.data.dto.response.MyTeamsResponse
import retrofit2.http.GET

interface MyTeamApi {

    @GET("/teams/me")
    suspend fun fetchMyTeamList(): MyTeamsResponse
}