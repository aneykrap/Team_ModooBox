package com.modoo.data.repository

import com.modoo.data.datasource.remote.TeamListRemoteDataSource
import com.modoo.data.dto.request.CreateTeamRequest
import com.modoo.data.dto.response.CreateTeamResponse
import com.modoo.data.dto.response.TeamDetailResponse
import com.modoo.data.dto.response.toDomain
import com.modoo.data.error.ApiException
import com.modoo.domain.model.CreateTeamInfo
import com.modoo.domain.model.CreateTeamResult
import com.modoo.domain.model.SearchArea
import com.modoo.domain.model.ShipmentExtractResult
import com.modoo.domain.model.ShipmentUploadError
import com.modoo.domain.model.TeamCard
import com.modoo.domain.model.TeamDetailInfo
import com.modoo.domain.model.UploadResult
import com.modoo.domain.repository.TeamListRepository
import jakarta.inject.Inject
import okhttp3.MultipartBody

class TeamListRepositoryImpl @Inject constructor(
    private val remoteDataSource: TeamListRemoteDataSource
) : TeamListRepository {

    override suspend fun fetchInterestTeamList(): Result<Map<String, List<TeamCard>>> {
        return runCatching {
            val regions = remoteDataSource.fetchInterestTeamList()
            regions.associate { region ->
                region.regionName to region.teams.map { it.toDomain() }
            }
        }
    }

    override suspend fun searchRegions(query: String): Result<List<SearchArea>> {
        return runCatching {
            remoteDataSource.searchRegions(query).map { it.toDomain() }
        }
    }

    override suspend fun likeTeam(teamId: Int): Result<String> {
        return runCatching {
            remoteDataSource.likeTeam(teamId).message
        }
    }

    override suspend fun cancelLikeTeam(teamId: Int): Result<String> {
        return runCatching {
            remoteDataSource.cancelLikeTeam(teamId).message
        }
    }

    override suspend fun createTeam(request: CreateTeamInfo): Result<CreateTeamResult> {
        val request = CreateTeamRequest(
            regionId = request.regionId,
            isImmediate = request.isImmediate,
            scheduledAt = request.scheduledAt
        )

        return runCatching {
            val response = remoteDataSource.createTeam(request)
            CreateTeamResult(
                teamId = response.teamId,
                isCreated = response.isCreated,
                scheduledAt = response.scheduledAt,
                message = response.message
            )
        }
    }

    override suspend fun uploadShipmentImage(image: MultipartBody.Part, teamId: Int): UploadResult {
        return try {
            val response = remoteDataSource.uploadShipmentImage(image, teamId)
            UploadResult.Success(response.toDomain())
        } catch (e: ApiException) {
            UploadResult.Failure(ShipmentUploadError(e.code, e.message ?: "알 수 없는 오류"))
        }
    }

    override suspend fun fetchTeamDetail(teamId: Int): Result<TeamDetailInfo> {
        return runCatching {
            remoteDataSource.fetchTeamDetail(teamId).toDomain()
        }
    }
}