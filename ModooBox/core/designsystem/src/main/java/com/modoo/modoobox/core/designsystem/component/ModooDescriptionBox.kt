package com.modoo.modoobox.core.designsystem.component

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.modoo.modoobox.core.designsystem.theme.ModooTheme

@Composable
fun ModooDescriptionBox(
    modifier : Modifier = Modifier,
    backGroundColor: Color = Color.White,
    borderColor: Color = Color(0xFF41B3F1),
    borderWidth: Dp = 1.dp,
    shape: Shape = RoundedCornerShape(8.dp),
    contentPadding: PaddingValues = PaddingValues(top = 12.dp, bottom = 12.dp, start = 18.dp, end = 80.dp),
    content: @Composable () -> Unit,
){
    Box(
        modifier = modifier
            .clip(shape)
            .background(color = backGroundColor)
            .border(
                width = borderWidth,
                color = borderColor,
                shape = shape
            )
            .padding(contentPadding),
        contentAlignment = Alignment.CenterStart
    ){
        content()
    }
}

@Preview
@Composable
private fun PreviewModooDescriptionBox() {
    Column(
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ){
        ModooDescriptionBox(
            modifier = Modifier,
            backGroundColor = Color.White,
            borderColor = Color(0xFF41B3F1),
            borderWidth = 1.dp,
            shape = RoundedCornerShape(topStart = 8.dp, topEnd = 8.dp, bottomStart = 8.dp, bottomEnd = 8.dp),
            content = {
                Column(
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ){
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                    ){
                        Text(
                            text = "송장번호",
                            style = ModooTheme.typography.cap1_10_reg,
                            color = ModooTheme.color.Black
                        )
                        Text(
                            text = "|",
                            style = ModooTheme.typography.cap1_10_reg,
                            color = ModooTheme.color.Gray3
                        )
                        Text(
                            text = "CJ대한통운 15100106673596",
                            style = ModooTheme.typography.cap1_10_reg,
                            color = ModooTheme.color.Black
                        )
                    }

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                    ){
                        Text(
                            text = "주문번호",
                            style = ModooTheme.typography.cap1_10_reg,
                            color = ModooTheme.color.Black
                        )
                        Text(
                            text = "|",
                            style = ModooTheme.typography.cap1_10_reg,
                            color = ModooTheme.color.Gray3
                        )
                        Text(
                            text = "5031036032587",
                            style = ModooTheme.typography.cap1_10_reg,
                            color = ModooTheme.color.Black
                        )
                    }
                }
            }
        )

        ModooDescriptionBox(
            modifier = Modifier,
            backGroundColor = Color(0xFFD7EDFC),
            borderColor = Color(0xFFD7EDFC),
            borderWidth = 1.dp,
            shape = RoundedCornerShape(topStart = 8.dp, topEnd = 8.dp, bottomStart = 8.dp, bottomEnd = 8.dp),
            contentPadding = PaddingValues(top = 12.dp, bottom = 12.dp, start = 18.dp, end = 30.dp),
            content = {
                Column(
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ){
                    Text(
                        text = "전라북도 해남군 화산면으로의 평균 배송일은 3.8일이에요.",
                        style = ModooTheme.typography.cap1_10_reg,
                        color = ModooTheme.color.Black
                    )
                    Text(
                        text = "팀배송 성공 시 예상 배송일은 1.4일이에요.",
                        style = ModooTheme.typography.cap1_10_reg,
                        color = ModooTheme.color.Black
                    )
                }
            }
        )
    }
}

