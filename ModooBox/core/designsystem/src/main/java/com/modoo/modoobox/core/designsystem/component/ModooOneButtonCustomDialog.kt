package com.modoo.modoobox.core.designsystem.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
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
import androidx.compose.ui.unit.dp
import com.modoo.modoobox.core.designsystem.theme.ModooTheme

@Composable
fun ModooOneButtonCustomDialog(
    title: String,
    content: @Composable () -> Unit = {},
    buttonContent: String,
    onDismissRequest: () -> Unit,
    onClickConfirm: () -> Unit,
    modifier: Modifier = Modifier,
) {
    ModooDialog(
        onDismissRequest = onDismissRequest
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp),
            contentAlignment = Alignment.Center
        ){
            Column(
                modifier = modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(8.dp))
                    .background(ModooTheme.color.White)
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = title,
                    style = ModooTheme.typography.head6_20_sb,
                    textAlign = TextAlign.Center,
                    color = ModooTheme.color.Black
                )
                Spacer(modifier = Modifier.height(12.dp))
                content()
                Spacer(modifier = Modifier.height(16.dp))

                ModooButton(
                    modifier = Modifier,
                    onClick = { onClickConfirm() },
                    backGroundColor = Color(0xFF41B3F1),
                    cornerRadius = 6.dp,
                    contentPadding = PaddingValues(horizontal = 50.dp, vertical = 8.dp),
                    enabled = true,
                    text = buttonContent,
                    textStyle = ModooTheme.typography.head8_16_sb,
                    textColor = ModooTheme.color.White,
                )
            }
        }
    }
}

@Composable
@Preview
private fun PreviewModooOneButtonCustomDialog() {

    ModooOneButtonCustomDialog(
        title = "사진 분석 완료",
        content = {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(4.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ){
                Row {
                    Text(text = "주문번호:  ", style = ModooTheme.typography.body4_12_bold, color = ModooTheme.color.Blue3)
                    Text(text = "0294802429402", style = ModooTheme.typography.body4_12_reg, color = ModooTheme.color.Black)
                }
                Row {
                    Text(text = "배송받는 주소:  ", style = ModooTheme.typography.body4_12_bold, color = ModooTheme.color.Blue3)
                    Text(text = "0294802429402", style = ModooTheme.typography.body4_12_reg, color = ModooTheme.color.Black)
                }

            }
        },
        buttonContent = "확인했어요",
        onDismissRequest = {},
        onClickConfirm = {},
    )
}

@Composable
@Preview
private fun PreviewModooOneButtonCustomDialog2() {

    ModooOneButtonCustomDialog(
        title = "사진 인식 오류",
        content = {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(4.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ){
                Row {
                    Text(text = "캡쳐된 사진에서 ", style = ModooTheme.typography.body4_12_reg, color = ModooTheme.color.Black)
                    Text(text = "주문번호", style = ModooTheme.typography.body4_12_bold, color = ModooTheme.color.Blue3)
                    Text(text = "가 확인되지 않아요.", style = ModooTheme.typography.body4_12_reg, color = ModooTheme.color.Black)
                }
                Text(text = "사진을 다시 확인해주세요.", style = ModooTheme.typography.body4_12_reg, color = ModooTheme.color.Black)

            }
        },
        buttonContent = "확인했어요",
        onDismissRequest = {},
        onClickConfirm = {},
    )
}

@Composable
@Preview
private fun PreviewModooOneButtonCustomDialog3() {

    ModooOneButtonCustomDialog(
        title = "택배 등록 오류",
        content = {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(4.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ){
                Row {
                    Text(text = "해당 ", style = ModooTheme.typography.body4_12_reg, color = ModooTheme.color.Black)
                    Text(text = "주문번호", style = ModooTheme.typography.body4_12_bold, color = ModooTheme.color.Blue3)
                    Text(text = "는 이미 사용된 번호입니다.", style = ModooTheme.typography.body4_12_reg, color = ModooTheme.color.Black)
                }
            }
        },
        buttonContent = "확인했어요",
        onDismissRequest = {},
        onClickConfirm = {},
    )
}
