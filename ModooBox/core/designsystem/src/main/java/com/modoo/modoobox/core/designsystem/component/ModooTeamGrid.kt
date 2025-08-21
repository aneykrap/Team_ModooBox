package com.modoo.modoobox.core.designsystem.component

import android.util.Log
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.times
import com.modoo.domain.model.TeamCard
import com.modoo.modoobox.core.designsystem.theme.ModooTheme
import kotlinx.coroutines.delay
import java.time.Duration
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import kotlin.math.ceil

@Composable
fun <T : TeamCard> ModooTeamGrid(
    modifier: Modifier = Modifier,
    address: String,
    teamList: List<T>,
    onTeamCardClick: (Int) -> Unit = {},
    onFavoriteClick: (Int) -> Unit = {},
    onFavoriteCancel: (Int) -> Unit = {},
    showToastMsg: () -> Unit = {}
) {
    val rowCount = ceil(teamList.size / 2f).toInt()
    val itemHeight = 100.dp
    val spacing = 8.dp
    val totalHeight = remember(teamList.size) {
        (rowCount * itemHeight) + ((rowCount - 1).coerceAtLeast(0) * spacing)
    }

    Column(
        modifier = modifier
            .fillMaxWidth()
    ) {

        Row(
            modifier = modifier,
            verticalAlignment = Alignment.CenterVertically
        ){
            Text(
                text = address,
                style = ModooTheme.typography.head6_20_sb,
                color = ModooTheme.color.Blue3
            )
            Text(
                text = "에 열린 팀",
                style = ModooTheme.typography.head6_20_sb,
                color = ModooTheme.color.Black
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            verticalArrangement = Arrangement.spacedBy(spacing),
            horizontalArrangement = Arrangement.spacedBy(5.dp),
            modifier = Modifier.fillMaxWidth().height(totalHeight)
        ) {
            items(teamList) { team ->

                val remainingTime by rememberUpdatedState(
                    calculateRemainingTime(team.createdAt, team.recruitTime)
                )
                val time by produceState(initialValue = remainingTime) {
                    while (true) {
                        value = calculateRemainingTime(team.createdAt, team.recruitTime)
                        delay(1000)
                    }
                }

                ModooTeamCard(
                    isOpened = team.isOpened,
                    location = team.location,
                    timeRemaining = time,
                    expectedOpenTime = team.expectedOpenTime.orEmpty(),
                    currentPeople = team.currentPeople,
                    targetPeople = team.targetPeople,
                    favoriteCount = team.favoriteCount ?: 0,
                    isFavorite = team.isFavorite,
                    onFavoriteClick = {
                        onFavoriteClick(team.id)
                    },
                    onFavoriteCancel = {
                        onFavoriteCancel(team.id)
                    },
                    onTeamCardClick = {
                        if (team.isOpened) {
                            onTeamCardClick(team.id)
                        } else {
                            showToastMsg()
                        }
                    }
                )
            }
        }
    }
}

fun calculateRemainingTime(createdAt: String?, recruitTime: Int?): String {
    if (createdAt == null || recruitTime == null) {
        Log.w("TimerError", "[NULL] createdAt 또는 recruitTime이 null입니다. createdAt=$createdAt, recruitTime=$recruitTime")
        return "00:00:00"
    }

    return try {
        Log.d("TimerDebug", "[INPUT] createdAt=$createdAt, recruitTime=$recruitTime")

        val formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss")
        val createdTime = LocalDateTime.parse(createdAt, formatter)
        Log.d("TimerDebug", "[PARSED] createdTime=$createdTime")

        val deadline = createdTime.plusHours(recruitTime.toLong())
        Log.d("TimerDebug", "[CALCULATED] deadline=$deadline")

        val now = LocalDateTime.now()
        Log.d("TimerDebug", "[NOW] currentTime=$now")

        if (now.isAfter(deadline)) {
            Log.i("TimerDebug", "[EXPIRED] now가 deadline을 지났습니다.")
            return "모집 시간 마감"
        }

        val duration = Duration.between(now, deadline)
        val totalSeconds = duration.seconds
        Log.d("TimerDebug", "[DURATION] totalSeconds=$totalSeconds")

        val hours = totalSeconds / 3600
        val minutes = (totalSeconds % 3600) / 60
        val seconds = totalSeconds % 60
        Log.d("TimerDebug", "[RESULT] $hours:$minutes:$seconds")

        String.format("%02d:%02d:%02d", hours, minutes, seconds)
    } catch (e: Exception) {
        Log.e("TimerError", "[EXCEPTION] 시간 계산 실패: ${e.message}, createdAt=$createdAt")
        "00:00:00"
    }
}



@Preview(showBackground = true)
@Composable
private fun PreviewModooTeamGrid() {
//    val dummyList = listOf(
//        DummyTeamCard(1, true, "강원 춘천시 동산면", "01:49:10", null, 14, 10, null, false),
//        DummyTeamCard(2, true, "강원 춘천시 동산면", "01:49:10", null, 8, 10, null, false),
//        DummyTeamCard(3, true, "강원 춘천시 동산면", "01:49:10", null, 3, 10, null, false),
//        DummyTeamCard(4, false, "강원 춘천시 동산면", null, "25/04/21 오후 7시", 0, 10, 18, true),
//    )
//
//    ModooTheme {
//        ModooTeamGrid(
//            address = "전라남도 군산시 옥도면",
//            teamList = dummyList
//        )
//    }
}

//// 🔵 임시 DummyTeamCard 정의
//data class DummyTeamCard(
//    override val id: Int,
//    override val isOpened: Boolean,
//    override val location: String,
//    override val timeRemaining: String?,
//    override val expectedOpenTime: String?,
//    override val currentPeople: Int,
//    override val targetPeople: Int,
//    override val favoriteCount: Int?,
//    override val isFavorite: Boolean
//) : TeamCard
