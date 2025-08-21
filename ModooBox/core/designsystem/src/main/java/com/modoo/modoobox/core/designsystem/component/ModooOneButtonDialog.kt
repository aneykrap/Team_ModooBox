package com.modoo.modoobox.core.designsystem.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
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
fun ModooOneButtonDialog(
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
private fun PreviewModooOneButtonDialog() {

    ModooOneButtonDialog(
        title = "팀 참여 완료!",
        content = {
            Text(
                text = "해당 송장번호가 등록되었습니다.\n팀이 모두 모이면 알림을 보내드릴게요!",
                style = ModooTheme.typography.body2_14_reg,
                textAlign = TextAlign.Center,
                color = ModooTheme.color.Black
            )
        },
        buttonContent = "확인했어요",
        onDismissRequest = {},
        onClickConfirm = {},
    )
}

//@Composable
//@Preview
//private fun PreviewModooOneButtonDialog2() {
//
//    ModooOneButtonDialog(
//        title = "택배 등록 오류",
//        content = "해당 송장번호 (은)는 전라북도 해남군 화산면 팀에\n" +
//                "참여할 수 없습니다.",
//        buttonContent = "확인했어요",
//        onDismissRequest = {},
//        onClickConfirm = {},
//    )
//}
//
//@Composable
//@Preview
//private fun PreviewModooOneButtonDialog3() {
//
//    ModooOneButtonDialog(
//        title = "사진 인식 오류",
//        content = "캡쳐된 사진에서 주문번호 (이)가 확인되지 않아요.\n" +
//                "사진을 다시 확인해주세요.",
//        buttonContent = "확인했어요",
//        onDismissRequest = {},
//        onClickConfirm = {},
//    )
//}
//
//@Composable
//@Preview
//private fun PreviewModooOneButtonDialog4() {
//
//    ModooOneButtonDialog(
//        title = "택배 등록 오류",
//        content = "해당 주문번호 (은)는 이미 사용된 번호입니다.",
//        buttonContent = "확인했어요",
//        onDismissRequest = {},
//        onClickConfirm = {},
//    )
//}
//
//@Composable
//@Preview
//private fun PreviewModooOneButtonDialog5() {
//
//    ModooOneButtonDialog(
//        title = "주문 화면 업로드 시 주의하세요!",
//        content = "캡쳐된 사진에는 주문번호, 주문 일자, 배송받는 주소,  배송비 정보가 꼭 한 화면에 보여야 합니다.\n" +
//                "이에 해당하지 않은 사진을 업로드할 경우 팀 참여가 \n" +
//                "거절될 수 있습니다.",
//        buttonContent = "확인했어요",
//        onDismissRequest = {},
//        onClickConfirm = {},
//    )
//}