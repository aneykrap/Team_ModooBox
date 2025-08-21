package com.modoo.modoobox.feature.settings.InterestArea

import com.modoo.domain.model.AreaInfo
import com.modoo.domain.repository.ProfileRepository
import com.modoo.domain.repository.TeamListRepository
import com.modoo.modoobox.core.designsystem.component.AreaAddBarStatus
import com.modoo.modoobox.core.utils.feature.base.BaseContainerHost
import dagger.hilt.android.lifecycle.HiltViewModel
import org.orbitmvi.orbit.viewmodel.container
import javax.inject.Inject

@HiltViewModel
class InterestAreaViewModel @Inject constructor(
    private val profileRepository: ProfileRepository,
    private val teamListRepository: TeamListRepository
): BaseContainerHost<InterestAreaUiState, InterestAreaSideEffect>() {

    override val container = container<InterestAreaUiState, InterestAreaSideEffect>(
        initialState = InterestAreaUiState()
    )

    fun fetchInterestAddress() = intent {
        try {
            val result = profileRepository.fetchInterestArea()
            result.onSuccess { areaList ->
                reduce {
                    state.copy(
                        registeredAreas = areaList
                    )
                }
            }.onFailure { e -> }
        } catch (e: Exception) {}
    }

    fun updateText(text: String) = intent {
        reduce {
            state.copy(
                text = text,
                status = if (text.isEmpty()) AreaAddBarStatus.Focused else AreaAddBarStatus.Active
            )
        }
        fetchSuggestions(text)
    }

    fun fetchSuggestions(query: String) = intent {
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
                    focused && state.text.isEmpty() -> AreaAddBarStatus.Focused
                    focused -> AreaAddBarStatus.Active
                    else -> AreaAddBarStatus.Inactive
                }
            )
        }
    }

    // 🔹 추천에서 선택했을 때
    fun selectSuggestion(area: AreaInfo) = intent {
        reduce {
            state.copy(
                text = area.region_name,
                selectedArea = area,
                status = AreaAddBarStatus.Inactive
            )
        }
    }

    // 🔹 주소 등록
    fun registerAddress() = intent {
        val selected = state.selectedArea
        if (
            selected != null &&
            selected !in state.registeredAreas &&
            state.registeredAreas.size < 5
        ) {
            reduce {
                state.copy(
                    registeredAreas = state.registeredAreas + selected,
                    selectedArea = null,
                    text = "",
                    status = AreaAddBarStatus.Inactive
                )
            }
        updateUserInterestAreas()
        }
    }

    // 🔹 삭제
    fun removeAddress(regionId: Int) = intent {
        reduce {
            state.copy(
                registeredAreas = state.registeredAreas.filterNot { it.region_id == regionId }
            )
        }
        updateUserInterestAreas()
    }

    private fun updateUserInterestAreas() = intent {
        if (
            state.registeredAreas.isNotEmpty()
        ) {
            val regionIds= state.registeredAreas.map { it.region_id }
            val result = profileRepository.updateUserInterestAreas(regionIds)

            result.onSuccess {

            }.onFailure {

            }
        }
    }
}

data class InterestAreaUiState(
    val text: String = "",
    val status: AreaAddBarStatus = AreaAddBarStatus.Inactive,
    val allLocations: List<AreaInfo> = emptyList(),
    val registeredAreas: List<AreaInfo> = emptyList(),
    val selectedArea: AreaInfo? = null
)

sealed interface InterestAreaSideEffect