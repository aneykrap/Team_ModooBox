package com.modoo.modoobox.feature.myteam

import com.modoo.domain.repository.MyTeamRepository
import com.modoo.modoobox.core.utils.feature.base.BaseContainerHost
import dagger.hilt.android.lifecycle.HiltViewModel
import org.orbitmvi.orbit.Container
import org.orbitmvi.orbit.viewmodel.container
import java.time.Duration
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import javax.inject.Inject

@HiltViewModel
class MyTeamViewModel @Inject constructor(
    private val myTeamRepository: MyTeamRepository
) : BaseContainerHost<MyTeamScreenState, MyTeamScreenSideEffect>(){

    override val container: Container<MyTeamScreenState, MyTeamScreenSideEffect> =
        container(initialState = MyTeamScreenState())

    init {
        fetchMyTeamList()
    }

    private fun fetchMyTeamList() = intent {
        val result = myTeamRepository.fetchMyTeams()

        result.onSuccess { (joinedTeams, likedTeams) ->
            val myTeamState = if (joinedTeams.isEmpty() && likedTeams.isEmpty()) {
                MyTeamState.BLANK
            } else {
                MyTeamState.NOT_BLANK
            }

            reduce {
                state.copy(
                    myTeamState = myTeamState,
                    joinedTeams = joinedTeams.map {
                        TeamInfo(
                            id = it.teamId,
                            address = it.regionName,
                            remainingTime = calculateRemainingTime(it.createdAt, it.recruitTime),
                            currentPeople = it.currentCount,
                            targetPeople = it.maxCapacity
                        )
                    },
                    likedTeams = likedTeams.map {
                        TeamInfo(
                            id = it.teamId,
                            address = it.regionName,
                            preservedDate = formatDate(it.scheduledAt),
                            currentPeople = it.likeCount,
                            targetPeople = 0
                        )
                    }
                )
            }
        }
    }

    // 시간 계산/날짜 포맷 함수 예시
    private fun calculateRemainingTime(createdAt: String, recruitTime: Int): String {
        val formatter = DateTimeFormatter.ISO_DATE_TIME
        val created = LocalDateTime.parse(createdAt, formatter)
        val deadline = created.plusHours(recruitTime.toLong())
        val now = LocalDateTime.now()
        val duration = Duration.between(now, deadline).seconds
        return formatToHHMMSS(duration.coerceAtLeast(0))
    }

    private fun formatDate(isoString: String): String {
        val dt = LocalDateTime.parse(isoString, DateTimeFormatter.ISO_DATE_TIME)
        return "${dt.year}년 ${dt.monthValue}월 ${dt.dayOfMonth}일"
    }

    private fun formatToHHMMSS(seconds: Long): String {
        val h = seconds / 3600
        val m = (seconds % 3600) / 60
        val s = seconds % 60
        return String.format("%02d:%02d:%02d", h, m, s)
    }
}

data class TeamInfo(
    val id: Int,
    val address: String,
    val remainingTime: String? = "",
    val preservedDate: String? = "",
    val currentPeople: Int = 0,
    val targetPeople: Int = 0,
)

enum class MyTeamState {
    LOADING,
    BLANK,
    NOT_BLANK
}

data class MyTeamScreenState(
    val myTeamState: MyTeamState = MyTeamState.LOADING,
    val joinedTeams: List<TeamInfo> = emptyList(),
    val likedTeams: List<TeamInfo> = emptyList()
)

sealed interface MyTeamScreenSideEffect

