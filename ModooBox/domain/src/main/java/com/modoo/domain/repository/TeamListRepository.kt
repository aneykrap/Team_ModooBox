package com.modoo.domain.repository

import com.modoo.domain.model.CreateTeamInfo
import com.modoo.domain.model.CreateTeamResult
import com.modoo.domain.model.SearchArea
import com.modoo.domain.model.ShipmentExtractResult
import com.modoo.domain.model.TeamCard
import com.modoo.domain.model.TeamDetailInfo
import com.modoo.domain.model.UploadResult
import okhttp3.MultipartBody

interface TeamListRepository {

    suspend fun fetchInterestTeamList(): Result<Map<String, List<TeamCard>>>

    suspend fun likeTeam(teamId: Int): Result<String>
    suspend fun cancelLikeTeam(teamId: Int): Result<String>
    suspend fun searchRegions(query: String): Result<List<SearchArea>>

    suspend fun createTeam(request: CreateTeamInfo): Result<CreateTeamResult>
    suspend fun uploadShipmentImage(image: MultipartBody.Part, teamId: Int): UploadResult

    suspend fun fetchTeamDetail(teamId: Int): Result<TeamDetailInfo>

}