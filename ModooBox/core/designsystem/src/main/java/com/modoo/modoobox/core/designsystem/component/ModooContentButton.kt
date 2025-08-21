package com.modoo.modoobox.core.designsystem.component

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.modoo.modoobox.core.designsystem.theme.ModooTheme

@Composable
fun ModooContentButton(
    modifier: Modifier = Modifier,
    onClick: () -> Unit,
    backGroundColor: Color = Color(0xFF41B3F1),
    borderColor: Color = Color.Transparent,
    borderWidth: Dp = 0.dp,
    cornerRadius: Dp = 6.dp,
    contentPadding: PaddingValues = PaddingValues(horizontal = 14.dp, vertical = 10.dp),
    enabled: Boolean = true,
    content: @Composable () -> Unit = {}
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(cornerRadius))
            .background(color = backGroundColor)
            .clickable(
                enabled = enabled,
                onClick = onClick
            )
            .border(
                width = borderWidth,
                color = borderColor,
                shape = RoundedCornerShape(cornerRadius)
            )
            .padding(contentPadding),
        contentAlignment = Alignment.Center
    ) {
        content()
    }
}

@Preview
@Composable
private fun PreviewModooContentButton() {
    ModooTheme {
        ModooContentButton(
            modifier = Modifier,
            onClick = {},
            content = {
                Column(
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ){
                    Text(
                        text = "송장번호 입력하기",
                        style = ModooTheme.typography.title3_13_b,
                        color = ModooTheme.color.White
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "택배를 직접 보내서\n송장번호를 알고 있는 경우 선택하세요",
                        style = ModooTheme.typography.cap1_7_reg,
                        color = ModooTheme.color.White,
                        textAlign = TextAlign.Center
                    )
                }
            }
        )
    }
}