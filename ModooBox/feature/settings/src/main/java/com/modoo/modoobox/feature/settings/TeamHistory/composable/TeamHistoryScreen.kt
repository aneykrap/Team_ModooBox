package com.modoo.modoobox.feature.settings.TeamHistory.composable

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Divider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.modoo.domain.model.TeamHistoryItem
import com.modoo.modoobox.core.designsystem.component.ModooPageTopbar
import com.modoo.modoobox.core.designsystem.component.ModooTeamHistoryRow
import com.modoo.modoobox.core.designsystem.theme.ModooTheme
import com.modoo.modoobox.feature.settings.TeamHistory.TeamHistoryUiState
import com.modoo.modoobox.feature.settings.TeamHistory.TeamHistoryViewModel
import org.orbitmvi.orbit.compose.collectAsState

@Composable
fun TeamHistoryContainer(
    modifier: Modifier = Modifier,
    viewModel: TeamHistoryViewModel = hiltViewModel(),
    onBackClicked: () -> Unit = {},
    onTeamClicked: (Int) -> Unit = {}
) {
    val state by viewModel.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.fetchTeamHistory()
    }

    TeamHistoryScreen(
        modifier = modifier,
        state = state,
        onBackClicked = onBackClicked,
        onTeamClicked = onTeamClicked
    )
}

@Composable
fun TeamHistoryScreen(
    modifier: Modifier = Modifier,
    state: TeamHistoryUiState,
    onBackClicked: () -> Unit = {},
    onTeamClicked: (Int) -> Unit = {}
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(ModooTheme.color.Gray1)
    ) {
        ModooPageTopbar(
            pageTitle = "참여한 팀 목록",
            showLeadingIcon = true,
            leadingIcon = {
                Image(
                    imageVector = ImageVector.vectorResource(id = com.modoo.modoobox.core.designsystem.R.drawable.icon_left_arrow),
                    contentDescription = "back"
                )
            },
            onLeadingIconClicked = onBackClicked
        )

        LazyColumn(modifier = Modifier.fillMaxSize()) {
            items(state.teamList) { item ->
                Divider(color = ModooTheme.color.Gray2, thickness = 1.dp)
                ModooTeamHistoryRow(
                    teamAddress = item.teamAddress,
                    joinedDate = item.joinedDate,
                    currentPeople = item.currentPeople,
                    targetPeople = item.targetPeople,
                    payback = item.payback ?: 0,
                    onClicked = { onTeamClicked(item.teamId) }
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewTeamHistoryScreen() {
    val dummyState = TeamHistoryUiState(
        teamList = List(3) {
            TeamHistoryItem(
                teamId = 1,
                teamAddress = "강원 춘천시 동산면",
                joinedDate = "2024년 4월 19일",
                currentPeople = 21,
                targetPeople = 10,
                payback = 6000
            )
        }
    )

    ModooTheme {
        TeamHistoryScreen(
            state = dummyState,
            onBackClicked = {},
            onTeamClicked = {}
        )
    }
}