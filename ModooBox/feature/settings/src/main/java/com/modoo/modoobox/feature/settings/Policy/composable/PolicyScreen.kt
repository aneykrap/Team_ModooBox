package com.modoo.modoobox.feature.settings.Policy.composable

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Divider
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
import com.modoo.modoobox.feature.settings.Policy.PolicyUiState
import com.modoo.modoobox.feature.settings.Policy.PolicyViewModel
import org.orbitmvi.orbit.compose.collectAsState

@Composable
fun PolicyContainer(
    modifier: Modifier = Modifier,
    viewModel: PolicyViewModel = hiltViewModel(),
    onBackClicked: () -> Unit = {},
) {
    val state by viewModel.collectAsState()


    PolicyScreen(
        modifier = modifier,
        state = state,
        onBackClicked = onBackClicked
    )
}

@Composable
fun PolicyScreen(
    modifier: Modifier = Modifier,
    state: PolicyUiState,
    onBackClicked: () -> Unit = {},
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(ModooTheme.color.White),
    ) {
        ModooPageTopbar(
            pageTitle = "약관 및 정책",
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


        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewPolicyScreen() {
    val dummyState = PolicyUiState(
    )

    ModooTheme {
        PolicyScreen(
            state = dummyState,
            onBackClicked = {},
        )
    }
}