package com.modoo.modoobox.feature.search.CreateTeam

import android.util.Log
import com.modoo.domain.model.AreaInfo
import com.modoo.domain.model.CreateTeamInfo
import com.modoo.domain.repository.TeamListRepository
import com.modoo.modoobox.core.designsystem.component.SearchBarStatus
import com.modoo.modoobox.core.utils.feature.base.BaseContainerHost
import dagger.hilt.android.lifecycle.HiltViewModel
import org.orbitmvi.orbit.Container
import org.orbitmvi.orbit.viewmodel.container
import java.time.LocalDateTime
import java.time.ZoneId
import java.time.ZonedDateTime
import java.time.format.DateTimeFormatter
import javax.inject.Inject

@Suppress("IMPLICIT_CAST_TO_ANY")
@HiltViewModel
class CreateTeamViewModel @Inject constructor(
    private val teamListRepository: TeamListRepository
) : BaseContainerHost<CreateTeamScreenState, CreateTeamScreenSideEffect>() {
    override val container: Container<CreateTeamScreenState, CreateTeamScreenSideEffect> =
        container(
            initialState = CreateTeamScreenState()
        )

    ////////// currentPage == 1일 때 사용 //////////
    fun updateText(text: String) = intent {
        val current = state.currentState
        if (current is CreateTeamPageState.Page1State) {
            reduce {
                state.copy(
                    currentState = current.copy(
                        text = text,
                        searchBarStatus = if (text.isEmpty()) SearchBarStatus.Focused else SearchBarStatus.Active
                    )
                )
            }
            fetchSuggestions(text)
        }
    }

    private fun fetchSuggestions(query: String) = intent {
        val current = state.currentState
        val result = teamListRepository.searchRegions(query)

        if (current is CreateTeamPageState.Page1State){
            result.onSuccess { areaList ->
                reduce {
                    state.copy(
                        currentState = current.copy(
                            allLocations = areaList.map { AreaInfo(it.id, it.name) }
                        )
                    )
                }
            }
        }
    }

    fun updateFocus(focused: Boolean) = intent {
        val current = state.currentState
        if (current is CreateTeamPageState.Page1State) {
            reduce {
                state.copy(
                    currentState = current.copy(
                        searchBarStatus = when {
                            focused && current.text.isEmpty() -> SearchBarStatus.Focused
                            focused -> SearchBarStatus.Active
                            else -> SearchBarStatus.Inactive
                        }
                    )
                )
            }
        }
    }

    fun selectSuggestion(selectedArea: AreaInfo) = intent {
        val current = state.currentState
        if (current is CreateTeamPageState.Page1State) {
            reduce {
                state.copy(
                    currentState = current.copy(
                        text = selectedArea.region_name,
                        selectedAreaId = selectedArea.region_id,
                        searchBarStatus = SearchBarStatus.Inactive,
                        selectedArea = selectedArea
                    )
                )
            }
        }
    }

    // 🔹 삭제
    fun removeAddress(regionId: Int) = intent {
        val current = state.currentState
        if (current is CreateTeamPageState.Page1State) {
            reduce {
                state.copy(
                    currentState = current.copy(
                        selectedArea = null
                    )
                )
            }
        }
    }

    /////////Page 2에서 사용하는 함수 ////////////
    fun selectRadioButton(option: Int) = intent {
        val current = state.currentState
        if (current is CreateTeamPageState.Page2State) {
            if (option == 1) {
                val now = ZonedDateTime.now(ZoneId.of("Asia/Seoul"))
                val flooredMinute = ((now.minute + 4) / 5) * 5

                reduce {
                    state.copy(
                        currentState = current.copy(
                            selectedOption = 1,
                            selectedYear = now.year,
                            selectedMonth = now.monthValue,
                            selectedDay = now.dayOfMonth,
                            selectedHour = now.hour,
                            selectedMinute = flooredMinute
                        )
                    )
                }
                Log.d("지금 옵션: ", "1")
            } else {
                reduce {
                    state.copy(
                        currentState = current.copy(
                            selectedOption = 0
                        )
                    )
                }
                Log.d("지금 옵션: ", "0")
            }
        }
    }



    fun showTimePickerDialog() = intent {
        reduce {
            state.copy(
                showTimePickerDialog = true
            )
        }
    }

    fun hideTimePickerDialog() = intent {
        reduce {
            state.copy(
                showTimePickerDialog = false
            )
        }
    }

    fun showDatePickerDialog() = intent {
        reduce {
            state.copy(
                showDatePickerDialog = true
            )
        }
    }

    fun hideDatePickerDialog() = intent {
        reduce {
            state.copy(
                showDatePickerDialog = false
            )
        }
    }

    fun setDateDialog(selectedMonth: Int, selectedDay: Int) = intent {
        val current = state.currentState
        if (current is CreateTeamPageState.Page2State) {
            reduce {
                state.copy(
                    currentState = current.copy(
                        selectedMonth = selectedMonth,
                        selectedDay = selectedDay,
                    )
                )
            }
        }
    }

    fun setTimeDialog(selectedHour: Int, selectedMinute: Int) = intent {
        val current = state.currentState
        if (current is CreateTeamPageState.Page2State) {
            reduce {
                state.copy(
                    currentState = current.copy(
                        selectedHour = selectedHour,
                        selectedMinute = selectedMinute,
                    )
                )
            }
        }
    }

    ////////////// 페이지 3에서 사용하는 함수 ///////////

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
        postSideEffect(CreateTeamScreenSideEffect.NavigateToSettings(packageName))
        reduce {
            state.copy(showPermissionDialog = false)
        }
    }

    fun navigateToNextPage() = intent {
        val nextPageState = when (val currentPage = state.currentState) {
            is CreateTeamPageState.Page1State -> {
                val now = ZonedDateTime.now(ZoneId.of("Asia/Seoul"))
                val roundedMinute = ((now.minute + 4) / 5) * 5

                reduce {
                    state.copy(
                        currentPage = 2,
                        currentState = CreateTeamPageState.Page2State(
                            selectedYear = now.year,
                            selectedMonth = now.monthValue,
                            selectedDay = now.dayOfMonth,
                            selectedHour = now.hour,
                            selectedMinute = roundedMinute
                        ),
                        selectedAreaId = currentPage.selectedAreaId
                    )
                }
            }
            is CreateTeamPageState.Page2State -> {
                val regionId = state.selectedAreaId
                val isImmediate = currentPage.selectedOption == 0

                Log.d("지금 옵션: ", currentPage.selectedOption.toString())
                Log.d("지금 immediate값: ", isImmediate.toString())

                val scheduledAt = if (!isImmediate) {
                    LocalDateTime.of(
                        currentPage.selectedYear,
                        currentPage.selectedMonth,
                        currentPage.selectedDay,
                        currentPage.selectedHour,
                        currentPage.selectedMinute
                    ).format(DateTimeFormatter.ISO_LOCAL_DATE_TIME)
                } else null

                val request = CreateTeamInfo(
                    regionId = regionId,
                    isImmediate = isImmediate,
                    scheduledAt = scheduledAt
                )

                val result = teamListRepository.createTeam(request)

                result.onSuccess { response ->
                    if (isImmediate) {
                        reduce {
                            state.copy(
                                currentPage = 3,
                                currentState = CreateTeamPageState.Page3State(),
                                createdTeamId = response.teamId
                            )
                        }
                    } else {
                        postSideEffect(CreateTeamScreenSideEffect.ShowToastMessage("팀이 예약 생성되었어요. 예약 시간이 되면 택배 등록 알림을 보내드릴게요."))
                        postSideEffect(CreateTeamScreenSideEffect.NavigateToTeamList)
                    }
                }.onFailure { e ->
                }
            }

            is CreateTeamPageState.Page3State -> {
                //팀 등록이 완료되었어요 이런 다이얼로그 하나 보이고
                //팀 리스트 화면으로 이동시키기
                postSideEffect(CreateTeamScreenSideEffect.NavigateToTeamList)
            }
        }
    }
}

data class CreateTeamScreenState(
    val currentPage: Int = 1,
    val totalPages: Int = 4,
    val currentState: CreateTeamPageState = CreateTeamPageState.Page1State(),
    val showDatePickerDialog: Boolean = false,
    val showTimePickerDialog: Boolean = false,

    val requestPhotoPermission: Boolean = false,
    val showPermissionDialog: Boolean = false,

    val selectedAreaId: Int = 0,
    val createdTeamId: Int = 0,
)

sealed class CreateTeamPageState {
    data class Page1State(
        val title: String = "팀을 만들 주소를 설정해 주세요",
        val text: String = "",
        val searchBarStatus: SearchBarStatus = SearchBarStatus.Inactive,
        val selectedArea: AreaInfo? = null,
        val selectedAreaId: Int = 0,
        val allLocations: List<AreaInfo> = emptyList(),
    ) : CreateTeamPageState()

    data class Page2State(
        val title: String = "팀이 개설될 시간을 설정해 주세요",
        val selectedOption: Int = 0, //0이면 지금 바로, 1이면 개설 예약
        val selectedYear: Int = 2025,
        val selectedMonth: Int = 5,
        val selectedDay: Int = 23,
        val selectedHour: Int = 12,
        val selectedMinute: Int = 0,
    ) : CreateTeamPageState()

    data class Page3State(
        val title: String = "해당 주소로 가는 택배를 등록해 주세요",
        val showNumberDialog: Boolean = false,
        val showCaptureDialog: Boolean = false,
        val registerSuccess: Boolean = false,  //등록 성공 여부
    ) : CreateTeamPageState()
}

sealed interface CreateTeamScreenSideEffect {
    data class NavigateToSettings(val packageName: String) : CreateTeamScreenSideEffect
    data object NavigateToTeamList: CreateTeamScreenSideEffect
    data class ShowToastMessage(val message: String): CreateTeamScreenSideEffect
}