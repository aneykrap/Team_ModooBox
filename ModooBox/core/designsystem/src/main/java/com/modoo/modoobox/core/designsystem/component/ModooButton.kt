package com.modoo.modoobox.core.designsystem.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.modoo.modoobox.core.designsystem.R
import com.modoo.modoobox.core.designsystem.theme.ModooTheme

@Composable
fun ModooButton(
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {},
    backGroundColor: Color = Color(0xFF41B3F1),
    borderColor: Color = Color.Transparent,
    borderWidth: Dp = 0.dp,
    cornerRadius: Dp = 0.dp,
    contentPadding: PaddingValues = PaddingValues(horizontal = 0.dp, vertical = 0.dp),
    enabled: Boolean = true,
    text: String = "button",
    textStyle: TextStyle,
    textColor: Color,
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
        Text(
            text = text,
            style = textStyle,
            color = textColor
        )
    }
}

@Composable
fun ModooButtonWithIcon(
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {},
    backGroundColor: Color = Color(0xFF41B3F1),
    borderColor: Color = Color.Transparent,
    borderWidth: Dp = 0.dp,
    cornerRadius: Dp = 0.dp,
    contentPadding: PaddingValues = PaddingValues(horizontal = 0.dp, vertical = 0.dp),
    enabled: Boolean = true,
    text: String = "button",
    textStyle: TextStyle,
    textColor: Color,
    leadingIcon: @Composable () -> Unit = {}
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
        Row(
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ){
            leadingIcon()
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = text,
                style = textStyle,
                color = textColor
            )
        }
    }
}

@Preview
@Composable
private fun PreviewModooButtonWithIcon() {
    ModooTheme {
        ModooButtonWithIcon(
            modifier = Modifier,
            onClick = {},
            backGroundColor = Color(0xFF41B3F1),
            cornerRadius = 6.dp,
            contentPadding = PaddingValues(horizontal = 11.dp, vertical = 10.dp),
            enabled = true,
            text = "갤러리에서 사진 선택하기 ",
            textStyle = ModooTheme.typography.title3_13_b,
            textColor = ModooTheme.color.White,
            leadingIcon = {
                Image(
                    imageVector = ImageVector.vectorResource(id = R.drawable.icon_gallery),
                    contentDescription = "gallery",
                    modifier = Modifier.size(20.dp)
                )
            }
        )
    }
}

//@Preview
//@Composable
//private fun PreviewModooButton() {
//    ModooTheme {
//        ModooButton(
//            modifier = Modifier,
//            onClick = {},
//            backGroundColor = Color(0xFF41B3F1),
//            cornerRadius = 6.dp,
//            contentPadding = PaddingValues(horizontal = 30.dp, vertical = 14.dp),
//            enabled = true,
//            text = "송장번호 입력하기",
//            textStyle = ModooTheme.typography.body1_15_reg,
//            textColor = ModooTheme.color.White
//        )
//    }
//}
//
//@Preview
//@Composable
//private fun PreviewModooButton2() {
//    ModooTheme {
//        ModooButton(
//            modifier = Modifier,
//            onClick = {},
//            backGroundColor = Color(0xFF41B3F1),
//            cornerRadius = 6.dp,
//            contentPadding = PaddingValues(horizontal = 30.dp, vertical = 14.dp),
//            enabled = true,
//            text = "등록하기",
//            textStyle = ModooTheme.typography.body1_15_reg,
//            textColor = ModooTheme.color.White
//        )
//    }
//}
//
//@Preview
//@Composable
//private fun PreviewModooButton3() {
//    ModooTheme {
//        ModooButton(
//            modifier = Modifier.fillMaxWidth(),
//            onClick = {},
//            backGroundColor = Color(0xFF41B3F1),
//            cornerRadius = 6.dp,
//            contentPadding = PaddingValues(horizontal = 30.dp, vertical = 14.dp),
//            enabled = true,
//            text = "다음",
//            textStyle = ModooTheme.typography.head7_18_sb,
//            textColor = ModooTheme.color.White
//        )
//    }
//}
//
//@Preview
//@Composable
//private fun PreviewModooButton4() {
//    ModooTheme {
//        ModooButton(
//            modifier = Modifier,
//            onClick = {},
//            backGroundColor = Color(0xFF41B3F1),
//            cornerRadius = 18.dp,
//            contentPadding = PaddingValues(horizontal = 49.dp, vertical = 12.dp),
//            enabled = true,
//            text = "홈으로 돌아가기",
//            textStyle = ModooTheme.typography.subtitle2_14_med,
//            textColor = ModooTheme.color.White
//        )
//    }
//}
//
//@Preview
//@Composable
//private fun PreviewModooButton5() {
//    ModooTheme {
//        ModooButton(
//            modifier = Modifier,
//            onClick = {},
//            backGroundColor = Color(0xFFB3DDF8),
//            cornerRadius = 6.dp,
//            contentPadding = PaddingValues(horizontal = 18.dp, vertical = 9.dp),
//            enabled = true,
//            text = "프로필 편집",
//            textStyle = ModooTheme.typography.cap1_11_reg,
//            textColor = ModooTheme.color.Black
//        )
//    }
//}