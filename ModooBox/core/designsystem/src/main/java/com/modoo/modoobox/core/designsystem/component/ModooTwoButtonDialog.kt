package com.modoo.modoobox.core.designsystem.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.modoo.modoobox.core.designsystem.theme.ModooTheme

@Composable
fun ModooTwoButtonDialog(
    title: String,
    content: String? = null,
    leftButtonContent: String,
    rightButtonContent: String,
    onDismissRequest: () -> Unit,
    onClickLeft: () -> Unit,
    onClickRight: () -> Unit,
) {
    ModooDialog(
        onDismissRequest = onDismissRequest,
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp),
            contentAlignment = Alignment.Center
        ){
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(8.dp))
                    .background(ModooTheme.color.White)
                    .padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Text(
                    text = title,
                    style = ModooTheme.typography.head6_20_sb,
                    textAlign = TextAlign.Center,
                    color = ModooTheme.color.Black
                )

                if (content != null) {
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = content,
                        style = ModooTheme.typography.body2_14_reg,
                        textAlign = TextAlign.Center,
                        color = ModooTheme.color.Black
                    )
                }

                Spacer(modifier = Modifier.height(24.dp))
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                ) {
                    ModooButton(
                        onClick = { onClickLeft() },
                        backGroundColor = ModooTheme.color.White,
                        borderColor = Color(0xFFB3DDF8),
                        borderWidth = 1.dp,
                        cornerRadius = 4.dp,
                        contentPadding = PaddingValues(horizontal = 6.dp, vertical = 13.dp),
                        text = leftButtonContent,
                        textStyle = ModooTheme.typography.subtitle2_14_med,
                        textColor = ModooTheme.color.Gray5,
                        modifier = Modifier.weight(1f)
                    )
                    Spacer(modifier = Modifier.width(7.dp))
                    ModooButton(
                        onClick = { onClickRight() },
                        backGroundColor = Color(0xFF41B3F1),
                        borderColor = Color(0xFF41B3F1),
                        borderWidth = 1.dp,
                        cornerRadius = 4.dp,
                        contentPadding = PaddingValues(horizontal = 6.dp, vertical = 13.dp),
                        text = rightButtonContent,
                        textStyle = ModooTheme.typography.subtitle2_14_med,
                        textColor = ModooTheme.color.White,
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun PreviewModooTwoButtonDialog() {
    ModooTwoButtonDialog(
        title = "권한 설정",
        content = "모두의택배 (이)가 내 갤러리에 \n" +
                "접근하도록 허용할까요?",
        leftButtonContent = "거부하기",
        rightButtonContent = "허용하기",
        onDismissRequest = {},
        onClickLeft = { },
        onClickRight = { },
    )
}