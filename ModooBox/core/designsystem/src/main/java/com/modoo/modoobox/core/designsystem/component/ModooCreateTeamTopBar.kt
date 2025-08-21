package com.modoo.modoobox.core.designsystem.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.modoo.modoobox.core.designsystem.theme.ModooTheme

@Composable
fun ModooCreateTeamTopBar(
    modifier: Modifier = Modifier,
    totalPages: Int,
    currentPage: Int,
    title: String = "제목을 입력하세요",
){
    Column(
        modifier = modifier
            .fillMaxWidth()
            .height(135.dp)
            .background(ModooTheme.color.White),
        verticalArrangement = Arrangement.Bottom
    ) {
        Text(
            text = title,
            style = ModooTheme.typography.head5_22_sb,
            color = ModooTheme.color.Black,
            modifier = Modifier.padding(start = 26.dp, bottom = 30.dp)
        )

        ModooProgressIndicator(
            modifier = Modifier.fillMaxWidth(),
            totalPages = totalPages,
            currentPage = currentPage
        )
    }

}


@Composable
@Preview
fun PreviewModooCreateTeamTopBar(){
    ModooCreateTeamTopBar(
        totalPages = 4,
        currentPage = 2,
        title = "새로운 팀 만들기"
    )
}