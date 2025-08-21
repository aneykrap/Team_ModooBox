package com.modoo.modoobox.core.designsystem.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.ui.Alignment
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.zIndex
import com.modoo.modoobox.core.designsystem.R
import com.modoo.modoobox.core.designsystem.theme.ModooTheme

@Composable
fun ModooRegisterDialog(
    title: String,
    leftButtonContent: @Composable () -> Unit = {},
    rightButtonContent: @Composable () -> Unit = {},
    onDismissRequest: () -> Unit,
    onClickLeft: () -> Unit,
    onClickRight: () -> Unit,
) {
    ModooDialog(
        onDismissRequest = onDismissRequest,
    ) {
        Box{
            Column(
                modifier = Modifier
                    .padding(horizontal = 35.dp)
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(8.dp))
                    .background(ModooTheme.color.White)
                    .padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth()
                ){
                    Text(
                        modifier = Modifier.weight(1f),
                        text = title,
                        style = ModooTheme.typography.head6_20_sb,
                        textAlign = TextAlign.Center,
                        color = ModooTheme.color.Black
                    )
                    Image(
                        imageVector = ImageVector.vectorResource(id = R.drawable.icon_close),
                        contentDescription = "close button",
                        modifier = Modifier.size(12.dp).padding(end = 20.dp, top = 20.dp)
                    )
                }

                Spacer(modifier = Modifier.height(24.dp))
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                ) {
                    ModooContentButton(
                        modifier = Modifier.weight(1f),
                        onClick = { onClickLeft() },
                        content = {
                            leftButtonContent()
                        }
                    )
                    Spacer(modifier = Modifier.width(7.dp))
                    ModooContentButton(
                        modifier = Modifier.weight(1f),
                        onClick = { onClickRight() },
                        content = {
                            rightButtonContent()
                        }
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun PreviewModooRegisterDialog() {
    ModooRegisterDialog(
        title = "택배 등록하기",
        leftButtonContent = {
            Text(
                text = "송장 사진 촬영하기",
                style = ModooTheme.typography.title3_13_b,
                color = ModooTheme.color.White
            )
        },
        rightButtonContent = {
            Text(
                text = "주문 화면 캡쳐하기",
                style = ModooTheme.typography.title3_13_b,
                color = ModooTheme.color.White
            )
        },
        onDismissRequest = {},
        onClickLeft = { },
        onClickRight = { },
    )
}