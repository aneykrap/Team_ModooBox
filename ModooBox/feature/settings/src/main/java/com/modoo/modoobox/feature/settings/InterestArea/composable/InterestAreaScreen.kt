package com.modoo.modoobox.feature.settings.InterestArea.composable

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.modoo.domain.model.AreaInfo
import com.modoo.modoobox.core.designsystem.component.AreaAddBarStatus
import com.modoo.modoobox.core.designsystem.component.ModooAddedAreaRow
import com.modoo.modoobox.core.designsystem.component.ModooAreaAddBar
import com.modoo.modoobox.core.designsystem.component.ModooPageTopbar
import com.modoo.modoobox.core.designsystem.theme.ModooTheme
import com.modoo.modoobox.feature.settings.InterestArea.InterestAreaUiState
import com.modoo.modoobox.feature.settings.InterestArea.InterestAreaViewModel
import org.orbitmvi.orbit.compose.collectAsState

@Composable
fun InterestAreaContainer(
    modifier: Modifier = Modifier,
    viewModel: InterestAreaViewModel = hiltViewModel(),
    onBackClicked: () -> Unit = {},
) {
    val state by viewModel.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.fetchInterestAddress()
    }

    InterestAreaScreen(
        modifier = modifier,
        state = state,
        onBackClicked = onBackClicked,
        onTextChanged = viewModel::updateText,
        onFocusChanged = viewModel::updateFocus,
        onSuggestionClicked = viewModel::selectSuggestion,
        onRegisterClicked = viewModel::registerAddress,
        onAddressDismiss = viewModel::removeAddress,
    )
}

@Composable
fun InterestAreaScreen(
    modifier: Modifier = Modifier,
    state: InterestAreaUiState,
    onBackClicked: () -> Unit = {},
    onTextChanged: (String) -> Unit = {},
    onFocusChanged: (Boolean) -> Unit = {},
    onSuggestionClicked: (AreaInfo) -> Unit = {},
    onRegisterClicked: () -> Unit = {},
    onAddressDismiss: (Int) -> Unit = {},
) {
    val scrollState = rememberScrollState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(ModooTheme.color.White),
    ) {
        ModooPageTopbar(
            pageTitle = "관심 지역 설정",
            showLeadingIcon = true,
            leadingIcon = {
                Image(
                    imageVector = ImageVector.vectorResource(id = com.modoo.modoobox.core.designsystem.R.drawable.icon_left_arrow),
                    contentDescription = "back"
                )
            },
            onLeadingIconClicked = onBackClicked
        )

        Column(
            modifier = Modifier
                .weight(1f)
                .padding(horizontal = 15.dp, vertical = 0.dp)
        ){
            //페이지별 내용물 작성
            Text(
                modifier = Modifier.padding(top = 15.dp),
                text = "알림 받을 물류취약지역 설정하기",
                style = ModooTheme.typography.head6_20_sb,
                color = ModooTheme.color.Black
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "등록한 지역에 팀이 생성되면 푸시 알림을 보내드려요.\n관심 지역은 최대 5개까지 등록 가능해요.",
                style = ModooTheme.typography.subtitle2_14_med,
                color = ModooTheme.color.Black
            )

            Spacer(modifier = Modifier.height(31.dp))
            ModooAreaAddBar(
                value = state.text,
                status = state.status,
                suggestions = state.allLocations,
                onValueChange = onTextChanged,
                onFocusChanged = onFocusChanged,
                onSuggestionClick = onSuggestionClicked,
                onAddClick = onRegisterClicked,
                modifier = Modifier.padding(top = 15.dp)
            )

            if (state.registeredAreas.isEmpty()) {
                Column(
                    modifier = Modifier.weight(1f).fillMaxWidth(),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ){
                    Text(
                        text = "등록된 지역이 없습니다.",
                        style = ModooTheme.typography.body1_15_reg,
                        color = ModooTheme.color.Gray6,
                        textAlign = TextAlign.Center,
                    )
                }
            } else {
                Column(
                    modifier = Modifier.weight(1f).fillMaxWidth(),
                    verticalArrangement = Arrangement.Top,
                    horizontalAlignment = Alignment.CenterHorizontally
                ){
                    Spacer(modifier = Modifier.height(40.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth()
                    ){
                        Spacer(modifier = Modifier.weight(1f))
                        Text(
                            text = "${state.registeredAreas.size}/5",
                            style = ModooTheme.typography.body3_13_reg,
                            color = ModooTheme.color.Gray4,
                            textAlign = TextAlign.Right,
                            modifier = Modifier.padding(end = 3.dp, bottom = 5.dp)
                        )
                    }
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        state.registeredAreas.forEach { address ->
                            ModooAddedAreaRow(
                                areaInfo = address,
                                onDismiss = onAddressDismiss
                            )
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewInterestAreaScreen() {
    val dummyState = InterestAreaUiState(
        text = "",
        status = AreaAddBarStatus.Inactive,
        allLocations = listOf<AreaInfo>(),
        registeredAreas = listOf<AreaInfo>()
    )

    InterestAreaScreen(
        state = dummyState
    )
}