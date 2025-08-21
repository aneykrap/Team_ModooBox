package com.modoo.modoobox.feature.settings.Payback.composable

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Divider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.modoo.modoobox.core.designsystem.component.ModooButton
import com.modoo.modoobox.core.designsystem.component.ModooPageTopbar
import com.modoo.modoobox.core.designsystem.theme.ModooTheme
import com.modoo.modoobox.feature.settings.Payback.PaybackUiState
import com.modoo.modoobox.feature.settings.Payback.PaybackViewModel
import org.orbitmvi.orbit.compose.collectAsState

@Composable
fun PaybackContainer(
    modifier: Modifier = Modifier,
    viewModel: PaybackViewModel = hiltViewModel(),
    onBackClicked: () -> Unit = {},
) {
    val state by viewModel.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.fetchPayback()
    }

    PaybackScreen(
        modifier = modifier,
        state = state,
        onBackClicked = onBackClicked,
        onSendClicked = {  }
    )
}

@Composable
fun PaybackScreen(
    modifier: Modifier = Modifier,
    state: PaybackUiState,
    onBackClicked: () -> Unit = {},
    onSendClicked: () -> Unit = {}
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(ModooTheme.color.Gray1),
    ) {
        ModooPageTopbar(
            pageTitle = "택배비 페이백",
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
                .fillMaxSize()
                .weight(1f)
                .background(ModooTheme.color.White),
            horizontalAlignment = Alignment.CenterHorizontally,
        ){
            Divider(color = Color.LightGray, thickness = 1.dp)
            Spacer(modifier = Modifier.height(40.dp))
            Text(
                text = "지금까지 받은 택배비예요",
                style = ModooTheme.typography.body4_12_reg,
                color = ModooTheme.color.Black
            )
            Text(
                modifier = Modifier.padding(top = 5.dp),
                text = "${state.totalPayback}원",
                style = ModooTheme.typography.head3_26_sb,
                color = ModooTheme.color.Blue3
            )
            ModooButton(
                modifier = Modifier.padding(top = 32.dp),
                onClick = { onSendClicked() },
                backGroundColor = ModooTheme.color.Blue3,
                cornerRadius = 6.dp,
                contentPadding = PaddingValues(horizontal = 25.dp, vertical = 6.5.dp),
                enabled = true,
                text = "내 계좌로 보내기",
                textStyle = ModooTheme.typography.subtitle2_14_med,
                textColor = ModooTheme.color.White
            )

        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewPaybackScreen() {
    val dummyState = PaybackUiState(
        totalPayback = 44000
    )

    ModooTheme {
        PaybackScreen(
            state = dummyState,
            onBackClicked = {},
            onSendClicked = {}
        )
    }
}