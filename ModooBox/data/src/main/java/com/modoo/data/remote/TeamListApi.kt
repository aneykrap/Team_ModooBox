package com.modoo.data.remote

import com.modoo.data.dto.request.CreateTeamRequest
import com.modoo.data.dto.response.CreateTeamResponse
import com.modoo.data.dto.response.InterestRegionListResponse
import com.modoo.data.dto.response.LikeResponse
import com.modoo.data.dto.response.SearchAreaResponse
import com.modoo.data.dto.response.ShipmentExtractResponse
import com.modoo.data.dto.response.TeamDetailResponse
import okhttp3.MultipartBody
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.Multipart
import retrofit2.http.POST
import retrofit2.http.Part
import retrofit2.http.Path
import retrofit2.http.Query

interface TeamListApi {

    @GET("/teams/by-interest")
    suspend fun fetchInterestTeamList(): InterestRegionListResponse

    @POST("/teams/{team_id}/like")
    suspend fun likeTeam(
        @Path("team_id") teamId: Int
    ): LikeResponse

    @DELETE("/teams/{team_id}/like")
    suspend fun cancelLikeTeam(
        @Path("team_id") teamId: Int
    ): LikeResponse

    @GET("/regions")
    suspend fun searchRegions(
        @Query("query") query: String
    ): List<SearchAreaResponse>

    @POST("/teams/create")
    suspend fun createTeam(
        @Body request: CreateTeamRequest
    ): CreateTeamResponse

    @GET("/teams/{team_id}/detail")
    suspend fun fetchTeamDetail(
        @Path("team_id") teamId: Int
    ): TeamDetailResponse

}

