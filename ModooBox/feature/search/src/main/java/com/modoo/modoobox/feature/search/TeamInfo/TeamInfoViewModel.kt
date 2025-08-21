package com.modoo.modoobox.feature.search.TeamInfo

import androidx.lifecycle.SavedStateHandle
import androidx.navigation.toRoute
import com.modoo.domain.model.DeliveryStep
import com.modoo.domain.repository.TeamListRepository
import com.modoo.modoobox.core.designsystem.component.calculateRemainingTime
import com.modoo.modoobox.core.utils.feature.base.BaseContainerHost
import com.modoo.modoobox.feature.search.SearchRoute
import dagger.hilt.android.lifecycle.HiltViewModel
import org.orbitmvi.orbit.Container
import org.orbitmvi.orbit.viewmodel.container
import javax.inject.Inject

@HiltViewModel
class TeamInfoViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val teamListRepository: TeamListRepository
): BaseContainerHost<TeamInfoUiState, TeamInfoSideEffect>(){

    override val container : Container<TeamInfoUiState, TeamInfoSideEffect> =
        container(initialState = TeamInfoUiState())

    private val teamId = savedStateHandle.toRoute<SearchRoute.TeamInfo>().id

    fun loadTeamInfo() = intent {
        val result = teamListRepository.fetchTeamDetail(teamId)
        result.onSuccess { info ->
            val participationState = when (info.userState) {
                "Joined" -> when (info.teamState) {
                    "NotSuccess" -> ParticipationState.Joined
                    "FirstStageSuccess" -> ParticipationState.FirstStageSuccess
                    "SecondStageSuccess" -> ParticipationState.SecondStageSuccess
                    "ThirdStageSuccess" -> ParticipationState.ThirdStageSuccess
                    "Failed" -> ParticipationState.Failed
                    else -> ParticipationState.NotJoined
                }
                else -> when (info.teamState) {
                    "NotSuccess" -> ParticipationState.NotJoined
                    "FirstStageSuccess" -> ParticipationState.FirstStageSuccess
                    "SecondStageSuccess" -> ParticipationState.SecondStageSuccess
                    "ThirdStageSuccess" -> ParticipationState.ThirdStageSuccess
                    "Failed" -> ParticipationState.Failed
                    else -> ParticipationState.NotJoined
                }
            }

            reduce {
                state.copy(
                    participationState = participationState,
                    address = info.regionName,
                    remainingTime = calculateRemainingTime(info.createdAt, info.maxRecruitTime),
                    currentParcelCount = info.currentCount,
                    maxParcelCount = info.maxCapacity,
                    averageDays = info.avgDeliveryDays,
                    expectedDays = info.expectedDays,
                    hasJoined = info.userState == "Joined",
                    successThresholds = info.deliverySteps
                )
            }
        }
    }


    fun onTooltipClosed() = intent {
        reduce { state.copy(showTooltip = false) }
    }

    //갤러리 접근 관련 함수
    fun onPermissionRequested() = intent {
        reduce {
            state.copy(requestPhotoPermission = true)
        }
    }

    fun onPermissionHandled() = intent {
        reduce {
            state.copy(requestPhotoPermission = false)
        }
    }

    fun showPermissionDialog() = intent {
        reduce {
            state.copy(showPermissionDialog = true)
        }
    }

    fun hidePermissionDialog() = intent {
        reduce {
            state.copy(showPermissionDialog = false)
        }
    }

    fun onPermissionSettingClick(packageName: String) = intent {
        postSideEffect(TeamInfoSideEffect.NavigateToSettings(packageName))
        reduce {
            state.copy(showPermissionDialog = false)
        }
    }

    fun onShareClicked() = intent {
        //카카오톡 보내는 API 붙이기
    }
}

data class TeamInfoUiState(
    val participationState: ParticipationState = ParticipationState.NotJoined,
    val address: String = "", // 전라북도 해남군 화산면
    val remainingTime: String = "00:00:00",
    val currentParcelCount: Int = 0,
    val maxParcelCount: Int = 0,
    val averageDays: Float = 0f, // 평균 배송일
    val expectedDays: Float = 0f, // 예상 배송일
    val showTooltip: Boolean = false,
    val hasJoined: Boolean = false,
    val invoiceNumber: String? = null,
    val orderNumber: String? = null,
    val requestPhotoPermission: Boolean = false,
    val showPermissionDialog: Boolean = false,
    val successThresholds: List<DeliveryStep> = emptyList()
)

enum class ParticipationState {
    NotJoined,
    Joined,
    FirstStageSuccess,
    SecondStageSuccess,
    ThirdStageSuccess,
    Failed
}


sealed interface TeamInfoSideEffect {
    data class NavigateToSettings(val packageName: String) : TeamInfoSideEffect
}