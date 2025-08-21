package com.modoo.modoobox.feature.settings.TeamHistory

import android.util.Log
import com.modoo.domain.model.TeamHistoryItem
import com.modoo.domain.repository.ProfileRepository
import com.modoo.modoobox.core.utils.feature.base.BaseContainerHost
import dagger.hilt.android.lifecycle.HiltViewModel
import org.orbitmvi.orbit.viewmodel.container
import javax.inject.Inject

@HiltViewModel
class TeamHistoryViewModel @Inject constructor(
    private val profileRepository: ProfileRepository
): BaseContainerHost<TeamHistoryUiState, TeamHistorySideEffect>() {

    override val container = container<TeamHistoryUiState, TeamHistorySideEffect>(
        initialState = TeamHistoryUiState()
    )

    fun fetchTeamHistory() = intent {
        val result = profileRepository.fetchTeamHistory()

        result
            .onSuccess { items ->
                reduce { state.copy(teamList = items) }
            }
            .onFailure {
                Log.e("TeamHistory", "팀 히스토리 불러오기 실패: ${it.message}")
            }
    }

}

data class TeamHistoryUiState(
    val teamList: List<TeamHistoryItem> = emptyList()
)

sealed interface TeamHistorySideEffect