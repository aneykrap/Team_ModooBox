package com.modoo.modoobox.feature.settings.Alert.composable

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.modoo.modoobox.core.designsystem.component.ModooPageTopbar
import com.modoo.modoobox.core.designsystem.theme.ModooTheme
import com.modoo.modoobox.feature.settings.Alert.AlertUiState
import com.modoo.modoobox.feature.settings.Alert.AlertViewModel
import com.modoo.modoobox.feature.settings.R
import org.orbitmvi.orbit.compose.collectAsState

@Composable
fun AlertContainer(
    modifier: Modifier = Modifier,
    viewModel: AlertViewModel = hiltViewModel(),
    onBackClicked: () -> Unit = {}
) {
    val state by viewModel.collectAsState()

    AlertScreen(
        modifier = modifier,
        state = state,
        onBackClicked = onBackClicked,
        onToggleTeamCreatedAlert = viewModel::toggleTeamCreatedAlert,
        onToggleTeamResultAlert = viewModel::toggleTeamResultAlert
    )
}

@Composable
fun AlertScreen(
    modifier: Modifier = Modifier,
    state: AlertUiState,
    onBackClicked: () -> Unit = {},
    onToggleTeamCreatedAlert: () -> Unit = {},
    onToggleTeamResultAlert: () -> Unit = {}
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(ModooTheme.color.Gray1)
    ) {
        ModooPageTopbar(
            pageTitle = "알림 설정",
            showLeadingIcon = true,
            leadingIcon = {
                Image(
                    imageVector = ImageVector.vectorResource(id = com.modoo.modoobox.core.designsystem.R.drawable.icon_left_arrow),
                    contentDescription = "back"
                )
            },
            onLeadingIconClicked = onBackClicked
        )

        Column(modifier = Modifier) {
            Spacer(modifier = Modifier.height(16.dp))

            Text(
                modifier = Modifier.padding(horizontal = 20.dp),
                text = "서비스 이용 알림",
                style = ModooTheme.typography.body3_13_reg,
                color = ModooTheme.color.Gray5
            )

            Spacer(modifier = Modifier.height(16.dp))

            AlertToggleItem(
                title = "팀 생성 알림",
                description = "관심 지역에 팀이 생성될 때 알려드려요",
                checked = state.teamCreatedAlertEnabled,
                onCheckedChange = onToggleTeamCreatedAlert
            )

            AlertToggleItem(
                title = "팀배송 모집 결과 알림",
                description = "참여한 팀배송에 성공/실패했을 때 알려드려요",
                checked = state.teamResultAlertEnabled,
                onCheckedChange = onToggleTeamResultAlert
            )
        }
    }
}

@Composable
fun AlertToggleItem(
    title: String,
    description: String,
    checked: Boolean,
    onCheckedChange: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White)
            .padding(horizontal = 16.dp, vertical = 20.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = ModooTheme.typography.subtitle1_16_med,
                    color = Color.Black
                )
                Text(
                    text = description,
                    style = ModooTheme.typography.body3_13_reg,
                    color = ModooTheme.color.Gray4
                )
            }
            Switch(
                checked = checked,
                onCheckedChange = { onCheckedChange() },
                colors = SwitchDefaults.colors(
                    checkedThumbColor = ModooTheme.color.White
                )
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewAlertScreen() {
    val previewState = AlertUiState(
        teamCreatedAlertEnabled = true,
        teamResultAlertEnabled = false
    )

    ModooTheme {
        AlertScreen(
            state = previewState,
            onBackClicked = {},
            onToggleTeamCreatedAlert = {},
            onToggleTeamResultAlert = {}
        )
    }
}