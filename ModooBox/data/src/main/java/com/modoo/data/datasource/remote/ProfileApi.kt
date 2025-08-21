package com.modoo.data.datasource.remote

import com.modoo.data.dto.request.UpdateInterestAreaRequest
import com.modoo.data.dto.request.UpdateProfileRequest
import com.modoo.data.dto.response.PaybackResponse
import com.modoo.data.dto.response.ProfileResponse
import com.modoo.data.dto.response.TeamHistoryListResponse
import com.modoo.data.dto.response.UpdateProfileResponse
import com.modoo.data.dto.response.InterestAreaResponse
import com.modoo.data.dto.response.PresignedUrlResponse
import com.modoo.data.dto.response.UpdateInterestAreaResponse
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Query

interface ProfileApi {
    @GET("/mypage")
    suspend fun fetchProfile(): ProfileResponse

    @GET("/mypage/teams")
    suspend fun fetchTeamHistory(): TeamHistoryListResponse

    @GET("/mypage/payback")
    suspend fun fetchPaybackHistory(): PaybackResponse

    @PUT("/mypage/profile")
    suspend fun updateProfile(
        @Body request: UpdateProfileRequest
    ): UpdateProfileResponse

    @GET("/user/interests")
    suspend fun fetchUserInterestAreas(): InterestAreaResponse

    @POST("/user/interests")
    suspend fun updateUserInterestAreas(
        @Body request: UpdateInterestAreaRequest
    ): UpdateInterestAreaResponse

    @GET("/upload/presign")
    suspend fun getPresignedUrl(
        @Query("file_name") fileName: String
    ): PresignedUrlResponse

}