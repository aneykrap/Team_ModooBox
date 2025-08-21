package com.modoo.data.datasource.remote

import android.util.Log
import com.modoo.data.dto.request.CreateTeamRequest
import com.modoo.data.dto.response.CreateTeamResponse
import com.modoo.data.dto.response.InterestRegionResponse
import com.modoo.data.dto.response.LikeResponse
import com.modoo.data.dto.response.SearchAreaResponse
import com.modoo.data.dto.response.ShipmentErrorWrapper
import com.modoo.data.dto.response.ShipmentExtractResponse
import com.modoo.data.dto.response.TeamDetailResponse
import com.modoo.data.error.ApiException
import com.modoo.data.error.RemoteError
import com.modoo.data.remote.RawResponseApi
import com.modoo.data.remote.TeamListApi
import kotlinx.serialization.json.Json
import okhttp3.MultipartBody
import retrofit2.HttpException
import javax.inject.Inject

class TeamListRemoteDataSource @Inject constructor(
    private val teamListApi: TeamListApi,
    private val rawResponseApi: RawResponseApi
) {

    suspend fun fetchInterestTeamList(): List<InterestRegionResponse> {
        return teamListApi.fetchInterestTeamList().regions
    }

    suspend fun searchRegions(query: String): List<SearchAreaResponse> {
        return teamListApi.searchRegions(query)
    }

    suspend fun likeTeam(teamId: Int): LikeResponse {
        return teamListApi.likeTeam(teamId)
    }

    suspend fun cancelLikeTeam(teamId: Int): LikeResponse {
        return teamListApi.cancelLikeTeam(teamId)
    }

    suspend fun createTeam(request: CreateTeamRequest): CreateTeamResponse {
        return teamListApi.createTeam(request)
    }

    suspend fun uploadShipmentImage(image: MultipartBody.Part, teamId: Int): ShipmentExtractResponse {
        return try {
            rawResponseApi.uploadShipmentImage(image, teamId)
        } catch (e: HttpException) {
            val errorBody = e.response()?.errorBody()?.string()

            val parsed = try {
                Json.decodeFromString<ShipmentErrorWrapper>(errorBody ?: "")
            } catch (ex: Exception) {
                throw ApiException("UNKNOWN", errorBody ?: "파싱 실패")
            }
            throw ApiException(parsed.detail.code, parsed.detail.message)
        }
    }


    suspend fun fetchTeamDetail(teamId: Int): TeamDetailResponse {
        return teamListApi.fetchTeamDetail(teamId)
    }

}