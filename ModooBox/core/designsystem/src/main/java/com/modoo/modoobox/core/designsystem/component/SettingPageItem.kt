package com.modoo.modoobox.core.designsystem.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.modoo.modoobox.core.designsystem.R
import com.modoo.modoobox.core.designsystem.theme.ModooTheme

@Composable
fun SettingPageItem(
    modifier: Modifier = Modifier,
    pageName: String = "",
    onClickContinue: () -> Unit = {},
    additionalText: String = "",
){
    Row(
        modifier = modifier
            .fillMaxWidth()
            .background(ModooTheme.color.White)
            .clickable { onClickContinue() }
            .padding(vertical = 22.dp, horizontal = 23.dp),
        horizontalArrangement = Arrangement.Start,
        verticalAlignment = Alignment.CenterVertically
    ){
        Text(
            modifier = Modifier.weight(1f),
            text = pageName,
            style = ModooTheme.typography.body1_15_reg,
            color = ModooTheme.color.Black
        )
        Row(
            modifier = Modifier,
            horizontalArrangement = Arrangement.End,
            verticalAlignment = Alignment.CenterVertically
        ){
            Text(
                text = additionalText,
                style = ModooTheme.typography.body1_15_reg,
                color = ModooTheme.color.Black
            )
            Spacer(modifier = Modifier.width(3.dp))
            Image(
                imageVector = ImageVector.vectorResource(id = R.drawable.icon_right_arrow),
                contentDescription = "next",
                modifier = modifier.size(20.dp)
            )
        }
    }
}

@Preview
@Composable
fun PreviewModooSettingPageItem(){
    SettingPageItem(
        modifier =  Modifier,
        pageName = "참여한 팀 목록",
        additionalText = "15팀",
        onClickContinue = {}
    )
}

@Preview
@Composable
fun PreviewModooSettingPageItem2(){
    SettingPageItem(
        modifier =  Modifier,
        pageName = "관심 지역 설정",
        onClickContinue = {}
    )
}