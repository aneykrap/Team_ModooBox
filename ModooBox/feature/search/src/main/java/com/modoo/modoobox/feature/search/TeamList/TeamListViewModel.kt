package com.modoo.modoobox.feature.search.TeamList

import com.modoo.domain.model.AreaInfo
import com.modoo.domain.model.TeamCard
import com.modoo.domain.repository.TeamListRepository
import com.modoo.modoobox.core.designsystem.component.SearchBarStatus
import com.modoo.modoobox.core.utils.feature.base.BaseContainerHost
import dagger.hilt.android.lifecycle.HiltViewModel
import org.orbitmvi.orbit.Container
import org.orbitmvi.orbit.viewmodel.container
import javax.inject.Inject

@HiltViewModel
class TeamListViewModel @Inject constructor(
    private val teamListRepository: TeamListRepository
) : BaseContainerHost<TeamListScreenState, TeamListScreenSideEffect>(){

    override val container: Container<TeamListScreenState, TeamListScreenSideEffect> =
        container(initialState = TeamListScreenState())

    init {
        fetchUserInterestedAreas()
    }

    // TODO:
    //  1. 유저의 관심 지역 불러오기 (state.interestedAreas에 저장)
    //  2. 관심 지역별로 팀 정보 불러오기 (String-List<TeamCard> 매핑)
    fun fetchUserInterestedAreas() = intent {
        val result = teamListRepository.fetchInterestTeamList()
        result.onSuccess { regionMap ->
            reduce {
                state.copy(
                    interestedAreas = regionMap.keys.toList(),
                    teamsByArea = regionMap
                )
            }
        }.onFailure {
            // 예외 처리
        }
    }

    //텍스트 입력 시, 자동으로 API로 추천검색어 띄워 줌
    fun updateText(text: String) = intent {
        reduce {
            state.copy(
                text = text,
                status = if (text.isEmpty()) SearchBarStatus.Focused else SearchBarStatus.Active
            )
        }
        fetchSuggestions(text)
    }

    private fun fetchSuggestions(query: String) = intent {
        val result = teamListRepository.searchRegions(query)
        result.onSuccess { areaList ->
            reduce {
                state.copy(allLocations = areaList.map { AreaInfo(it.id, it.name) })
            }
        }.onFailure { e -> }
    }

    fun updateFocus(focused: Boolean) = intent {
        reduce {
            state.copy(
                status = when {
                    focused && state.text.isEmpty() -> SearchBarStatus.Focused
                    focused -> SearchBarStatus.Active
                    else -> SearchBarStatus.Inactive
                }
            )
        }
    }

    fun selectSuggestion(selectedArea: AreaInfo) = intent {
        reduce {
            state.copy(
                text = selectedArea.region_name,
                selectedAreaId = selectedArea.region_id,
                status = SearchBarStatus.Inactive
            )
        }
    }

    fun likeTeam(teamId: Int) = intent {
        try {
            val result = teamListRepository.likeTeam(teamId)
            result.onSuccess { message ->
                val updatedTeamsByArea = state.teamsByArea.mapValues { (_, teams) ->
                    teams.map { team ->
                        if (team.id == teamId) team.copy(
                            isFavorite = true,
                            favoriteCount = team.favoriteCount?.plus(1)
                        ) else team
                    }
                }
                reduce {
                    state.copy(teamsByArea = updatedTeamsByArea)
                }
                showLikeMessage()
            }.onFailure { e ->
            }
        } catch (e: Exception) {
        }
    }

    fun cancelLikeTeam(teamId: Int) = intent {
        try {
            val result = teamListRepository.cancelLikeTeam(teamId)
            result.onSuccess { message ->
                val updatedTeamsByArea = state.teamsByArea.mapValues { (_, teams) ->
                    teams.map { team ->
                        if (team.id == teamId) team.copy(
                            isFavorite = false,
                            favoriteCount = team.favoriteCount?.minus(1)
                        ) else team
                    }
                }
                reduce {
                    state.copy(teamsByArea = updatedTeamsByArea)
                }
                showCancelMessage()
            }.onFailure { e ->
            }
        } catch (e: Exception) {
        }
    }

    fun showToastMessage() = intent {
        postSideEffect(TeamListScreenSideEffect.ShowToast("이 팀은 아직 개설되지 않았어요. 찜해두시면 개설될 때 알림을 보내드려요. 🍀"))
    }

    fun showLikeMessage() = intent {
        postSideEffect(TeamListScreenSideEffect.ShowToast("팀을 찜했어요\uD83D\uDC8C 팀이 개설되면 바로 알려드릴게요!"))
    }

    fun showCancelMessage() = intent {
        postSideEffect(TeamListScreenSideEffect.ShowToast("찜을 취소했어요."))
    }

    //만약 state.selectedArea가 null이면, 유저의 관심 지역별로 TeamCardGrid 다 보여주기.
    //만약 state.selectedArea가 null이 아니면, 그 selectedArea에 해당하는 TeamCardGrid 보여주기.

}

data class TeamListScreenState(
    val text: String = "",
    val status: SearchBarStatus = SearchBarStatus.Inactive,
    val selectedArea: String? = null,
    val selectedAreaId: Int = 0,
    val allLocations: List<AreaInfo> = emptyList(),
    val interestedAreas: List<String> = emptyList(),
    val teamsByArea: Map<String, List<TeamCard>> = emptyMap()
)

sealed interface TeamListScreenSideEffect {
    data class ShowToast(val message: String) :  TeamListScreenSideEffect
}


