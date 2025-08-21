package com.modoo.modoobox.core.designsystem.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.modoo.modoobox.core.designsystem.theme.ModooTheme

@Composable
fun ModooBottomNextRow(
    modifier: Modifier = Modifier,
    isButtonEnabled: Boolean = false,
    onButtonClicked: () -> Unit = {}
){
    val textColor = when (isButtonEnabled) {
        true -> Color.White
        false -> Color.Black
    }

    val buttonColor = when(isButtonEnabled) {
        true -> Color(0xFF41B3F1)
        false -> Color(0xFF205978)
    }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .background(Color(0xFFECF8FF))
            .padding(horizontal = 22.dp, vertical = 12.dp)
    ){
        ModooButton(
            modifier = Modifier.fillMaxWidth().padding(bottom = 30.dp),
            onClick = { onButtonClicked() },
            backGroundColor = buttonColor,
            cornerRadius = 6.dp,
            contentPadding = PaddingValues(horizontal = 30.dp, vertical = 14.dp),
            enabled = true,
            text = "다음",
            textStyle = ModooTheme.typography.subtitle2_14_med,
            textColor = textColor
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewModooBottomNextRow() {
    var isEnabled by remember { mutableStateOf(false) }

    ModooBottomNextRow(
        isButtonEnabled = isEnabled,
        onButtonClicked = {
            isEnabled = !isEnabled
        }
    )
}
