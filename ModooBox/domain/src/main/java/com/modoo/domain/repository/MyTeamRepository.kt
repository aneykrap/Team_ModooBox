package com.modoo.domain.repository

import com.modoo.domain.model.JoinedTeam
import com.modoo.domain.model.LikedTeam


interface MyTeamRepository {
    suspend fun fetchMyTeams(): Result<Pair<List<JoinedTeam>, List<LikedTeam>>>
}