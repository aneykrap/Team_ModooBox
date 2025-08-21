package com.modoo.modoobox.feature.search.TeamList.composable

import android.util.Log
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import com.modoo.domain.model.AreaInfo
import com.modoo.modoobox.core.designsystem.component.ModooAddButton
import com.modoo.modoobox.core.designsystem.component.ModooPageTopbar
import com.modoo.modoobox.core.designsystem.component.ModooSearchBar
import com.modoo.modoobox.core.designsystem.component.ModooTeamGrid
import com.modoo.modoobox.core.designsystem.component.SearchBarStatus
import com.modoo.modoobox.core.designsystem.theme.ModooTheme
import com.modoo.modoobox.feature.search.TeamList.TeamListScreenSideEffect
import com.modoo.modoobox.feature.search.TeamList.TeamListScreenState
import com.modoo.modoobox.feature.search.TeamList.TeamListViewModel
import org.orbitmvi.orbit.compose.collectAsState

@Composable
fun TeamListContainer(
    modifier: Modifier = Modifier,
    viewModel: TeamListViewModel = hiltViewModel(),
    onCreateTeamClicked:() -> Unit = {},
    navigateToTeamInfo: (Int) -> Unit = {},
){
    val state = viewModel.collectAsState().value
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current

    TeamListScreen(
        modifier = modifier,
        screenState = state,
        onTextChanged = viewModel::updateText,
        onFocusChanged = viewModel::updateFocus,
        onSuggestionClicked = viewModel::selectSuggestion,
        onTeamLiked = viewModel::likeTeam,
        onTeamLikeCanceled = viewModel::cancelLikeTeam,
        onTeamClicked = navigateToTeamInfo,  //특정 팀 선택 시 외부 화면으로 이동 (TeamInfo)
        onCreateTeamClicked = onCreateTeamClicked,  // 추가 버튼 선택 시 외부 화면으로 이동 (CreateTeam)
        onPreservedTeamClicked = viewModel::showToastMessage

    )

    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_RESUME) {
                viewModel.fetchUserInterestedAreas()
            }
        }

        lifecycleOwner.lifecycle.addObserver(observer)

        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
        }
    }


    LaunchedEffect(Unit) {
        viewModel.container.sideEffectFlow.collect { effect ->
            when (effect) {
                is TeamListScreenSideEffect.ShowToast -> {
                    Toast.makeText(context, effect.message, Toast.LENGTH_LONG).show()
                }
            }
        }
    }
}

@Composable
fun TeamListScreen(
    modifier: Modifier = Modifier,
    screenState: TeamListScreenState,
    onTextChanged: (String) -> Unit,
    onFocusChanged: (Boolean) -> Unit,
    onSuggestionClicked: (AreaInfo) -> Unit,
    onTeamLiked: (Int) -> Unit,
    onTeamLikeCanceled: (Int) -> Unit,
    onTeamClicked: (Int) -> Unit,
    onCreateTeamClicked: () -> Unit,
    onPreservedTeamClicked: () -> Unit = {},
) {
    val scrollState = rememberScrollState()

    Box(
        modifier = modifier.fillMaxSize()
    ){
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(color = ModooTheme.color.White)
        ) {
            ModooPageTopbar(
                modifier = Modifier,
                pageTitle = "열린 팀 찾기",
                showLeadingIcon = false
            )

            ModooSearchBar(
                modifier = Modifier.padding(horizontal = 15.dp, vertical = 0.dp),
                value = screenState.text,
                status = screenState.status,
                suggestions = screenState.allLocations,
                onValueChange = onTextChanged,
                onFocusChanged = onFocusChanged,
                onSuggestionClick = onSuggestionClicked,
            )

            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .padding(horizontal = 15.dp, vertical = 0.dp)
                    .verticalScroll(scrollState),
            ) {
                //검색한 지역이 있는지?
                screenState.selectedArea?.let { selected ->
                    //그 지역의 팀 리스트 다 가져오기
                    val teams = screenState.teamsByArea[selected] ?: emptyList()

                    if (teams.isEmpty()) {

                        Row(
                            modifier = Modifier.padding(vertical = 15.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ){
                            Text(
                                text = screenState.selectedArea,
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
                        Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ){
                            Text(
                                text = "해당 지역에 열린 팀이 없습니다.\n새로운 팀을 만들어주세요.",
                                style = ModooTheme.typography.subtitle2_14_med,
                                color = ModooTheme.color.Gray7,
                                textAlign = TextAlign.Center
                            )
                        }
                    } else {
                        ModooTeamGrid(
                            modifier = Modifier.padding(vertical = 15.dp),
                            address = selected,
                            teamList = teams,
                            onTeamCardClick = onTeamClicked,
                            onFavoriteClick = onTeamLiked,
                            onFavoriteCancel = onTeamLikeCanceled,
                            showToastMsg = onPreservedTeamClicked,
                        )
                    }
                } ?: run {  // 검색한 지역이 없는 경우 (관심 지역 다 보여주기)
                    screenState.interestedAreas.forEach { area ->
                        // 각 관심지역별로 팀 리스트 다 가져오기
                        val teams = screenState.teamsByArea[area].orEmpty()
                        if (teams.isNotEmpty()) {
                            ModooTeamGrid(
                                modifier = Modifier.padding(vertical = 15.dp),
                                address = area,
                                teamList = teams,
                                onTeamCardClick = onTeamClicked,
                                onFavoriteClick = onTeamLiked,
                                onFavoriteCancel = onTeamLikeCanceled,
                                showToastMsg = onPreservedTeamClicked,
                            )
                        }
                    }
                }
            }
        }

        Box(
            modifier = Modifier.padding(end = 9.dp, bottom = 9.dp).align(Alignment.BottomEnd)
        ){
            ModooAddButton(
                onClick = onCreateTeamClicked
            )
        }
    }
}

@Preview
@Composable
fun PreviewTeamListScreen(){
//    val dummyState = TeamListScreenState(
//        text = "",
//        status = SearchBarStatus.Inactive,
//        selectedArea = null, // 관심 지역 전체 보기
//        interestedAreas = listOf(
//            "전라남도 군산시 옥도면",
//            "전라북도 해남군 화산면"
//        ),
//        teamsByArea = mapOf(
//            "전라남도 군산시 옥도면" to listOf(
//                DummyTeamCard(1, true, "전라남도 군산시 옥도면", "01:49:10", null, 14, 10, null, false),
//                DummyTeamCard(2, true, "전라남도 군산시 옥도면", "01:49:10", null, 8, 10, null, false),
//            ),
//            "전라북도 해남군 화산면" to listOf(
//                DummyTeamCard(3, false, "전라북도 해남군 화산면", null, "25/04/21 오후 7시", 0, 10, 18, true)
//            )
//        )
//    )

//    TeamListScreen(
//        modifier = Modifier,
//        screenState = dummyState,
//        onTextChanged = {},
//        onFocusChanged = {},
//        onSuggestionClicked = {},
//        onTeamClicked = {},
//        onCreateTeamClicked = {},
//        onTeamLiked = {},
//        onTeamLikeCanceled = {}
//    )
}