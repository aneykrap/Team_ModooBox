package com.modoo.modoobox.feature.myteam.composable

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.modoo.modoobox.core.designsystem.R
import com.modoo.modoobox.core.designsystem.component.ModooButton
import com.modoo.modoobox.core.designsystem.component.ModooMyTeamRow
import com.modoo.modoobox.core.designsystem.component.ModooPageTopbar
import com.modoo.modoobox.core.designsystem.theme.ModooTheme
import com.modoo.modoobox.feature.myteam.MyTeamScreenState
import com.modoo.modoobox.feature.myteam.MyTeamState
import com.modoo.modoobox.feature.myteam.MyTeamViewModel
import com.modoo.modoobox.feature.myteam.TeamInfo
import kotlinx.coroutines.delay
import org.orbitmvi.orbit.compose.collectAsState

@Composable
fun MyTeamContainer(
    modifier: Modifier = Modifier,
    viewModel: MyTeamViewModel = hiltViewModel(),
    onCreateTeamClicked:() -> Unit = {},
    navigateToTeamInfo: (Int) -> Unit = {},
){
    val state = viewModel.collectAsState().value

    MyTeamScreen(
        modifier = modifier,
        screenState = state,
        onCreateTeamClicked = onCreateTeamClicked,
        onTeamClicked = navigateToTeamInfo
    )

    //사이드이펙트 (토스트나 다이얼로그 등) 처리가 필요하면 컨테이너에서 작업
}

fun parseToSeconds(time: String): Int {
    val parts = time.split(":").map { it.toIntOrNull() ?: 0 }
    return when (parts.size) {
        3 -> parts[0] * 3600 + parts[1] * 60 + parts[2]
        2 -> parts[0] * 60 + parts[1]
        1 -> parts[0]
        else -> 0
    }
}

fun formatToHHMMSS(seconds: Int): String {
    val h = seconds / 3600
    val m = (seconds % 3600) / 60
    val s = seconds % 60
    return String.format("%02d:%02d:%02d", h, m, s)
}


@Composable
fun MyTeamScreen(
    modifier: Modifier = Modifier,
    screenState: MyTeamScreenState,
    onCreateTeamClicked: () -> Unit,
    onTeamClicked: (Int) -> Unit
) {
    val scrollState = rememberScrollState()

    Box(
        modifier = modifier.fillMaxSize()
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(color = ModooTheme.color.White)
                .verticalScroll(scrollState)
        ) {
            ModooPageTopbar(
                modifier = Modifier,
                pageTitle = "참여 중인 팀",
                showLeadingIcon = false
            )
            when (screenState.myTeamState) {
                MyTeamState.LOADING -> {

                }
                MyTeamState.BLANK -> {
                    Column(
                        modifier = Modifier.fillMaxSize().background(ModooTheme.color.White),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ){
                        Spacer(modifier = Modifier.height(100.dp))
                        Image(
                            painter = painterResource(id = R.drawable.image_sad_truck),
                            modifier = Modifier
                                .size(width = 130.dp, height = 130.dp)
                                .padding(bottom = 30.dp),
                            contentDescription = "sad truck"
                        )
                        Text(
                            text = "지금 참여 중인 팀이 없어요.",
                            style = ModooTheme.typography.head8_16_sb,
                            color = ModooTheme.color.Gray5
                        )
                        ModooButton(
                            modifier = Modifier.padding(top = 50.dp),
                            onClick = onCreateTeamClicked,
                            backGroundColor = ModooTheme.color.Blue3,
                            cornerRadius = 18.dp,
                            contentPadding = PaddingValues(horizontal = 49.dp, vertical = 12.dp),
                            enabled = true,
                            text = "새로운 팀 만들기",
                            textStyle = ModooTheme.typography.subtitle2_14_med,
                            textColor = ModooTheme.color.White
                        )
                    }
                }
                MyTeamState.NOT_BLANK -> {
                    Column(modifier = Modifier.padding(top = 8.dp)) {
                        screenState.joinedTeams.forEach { team ->

                            var remaining by remember(team.id) {
                                mutableStateOf(parseToSeconds(team.remainingTime ?: "00:00:00"))
                            }

                            LaunchedEffect(team.id) {
                                while (remaining > 0) {
                                    delay(1000)
                                    remaining--
                                }
                            }

                            ModooMyTeamRow(
                                modifier = Modifier,
                                teamAddress = team.address,
                                isPreserved = false,
                                remainingTime = formatToHHMMSS(remaining),
                                currentPeople = team.currentPeople,
                                targetPeople = team.targetPeople,
                                onClicked = {onTeamClicked(team.id)}
                            )
                        }

                        if (screenState.likedTeams.isNotEmpty()) {
                            Text(
                                text = "찜한 팀",
                                modifier = Modifier.padding(horizontal = 18.dp, vertical = 25.dp),
                                style = ModooTheme.typography.head5_22_sb,
                                color = Color.Black
                            )

                            screenState.likedTeams.forEach { team ->
                                ModooMyTeamRow(
                                    teamAddress = team.address,
                                    isPreserved = true,
                                    preservedDate = team.preservedDate,
                                    currentPeople = team.currentPeople,
                                    targetPeople = team.targetPeople,
                                    onClicked = { onTeamClicked(team.id) }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Preview
@Composable
fun PreviewMyTeamScreen(){

    val dummyState = MyTeamScreenState(
        myTeamState = MyTeamState.NOT_BLANK,
        joinedTeams = listOf(
            TeamInfo(
                id = 1,
                address = "강원도 춘천시 동산면",
                remainingTime = "01:49:10",
                currentPeople = 21,
                targetPeople = 10
            ),
            TeamInfo(
                id = 2,
                address = "강원도 춘천시 동산면",
                remainingTime = "01:49:10",
                currentPeople = 15,
                targetPeople = 10
            )
        ),
        likedTeams = listOf(
            TeamInfo(
                id = 3,
                address = "강원도 춘천시 동산면",
                preservedDate = "25/04/21 오후 7시",
                currentPeople = 0,
                targetPeople = 10
            )
        )
    )

    MyTeamScreen(
        modifier = Modifier,
        screenState = dummyState,
        onCreateTeamClicked = {},
        onTeamClicked = {}
    )
}