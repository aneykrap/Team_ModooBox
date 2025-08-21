package com.modoo.modoobox.core.designsystem.component

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.modoo.modoobox.core.designsystem.theme.ModooTheme

@Composable
fun ModooRadioButton(
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {

    val containerColor = if (selected) Color(0xFFD7EDFC) else ModooTheme.color.Gray3
    val contentColor = if (selected) Color(0xFF1C91E6) else ModooTheme.color.Gray4

    Box(
        modifier = modifier
            .size(22.dp)
            .clip(CircleShape)
            .border(
                shape = CircleShape,
                width = 1.dp,
                color = Color.Transparent
            ).background(containerColor).clickable {
                onClick()
            },
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(6.dp)
                .clip(CircleShape)
                .background(contentColor)
        )
    }
}

@Preview
@Composable
private fun ModooRadioButtonPreview() {
    ModooRadioButton(
        selected = false,
        onClick = {}
    )
}

@Preview
@Composable
private fun ModooSelectedRadioButtonPreview() {
    ModooRadioButton(
        selected = true,
        onClick = {}
    )
}