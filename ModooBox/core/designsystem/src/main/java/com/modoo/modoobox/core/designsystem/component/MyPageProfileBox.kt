package com.modoo.modoobox.core.designsystem.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.modoo.modoobox.core.designsystem.theme.ModooTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.Column
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun MyPageProfileBox(
    modifier: Modifier = Modifier,
    nickname: String,
    totalPayback: String,
    teamSuccessCount: Int,
    photoUri: String,
    onEditProfileClicked: () -> Unit
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .background(ModooTheme.color.White)
            .padding(vertical = 20.dp, horizontal = 20.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Start
        ) {
            Column(
                modifier = Modifier,
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ){
                Box(
                    modifier = Modifier
                        .size(64.dp)
                ) {
                    ProfilePhotoBox(
                        modifier = Modifier.fillMaxSize(),
                        photoUri = photoUri
                    )
                }

                ModooButton(
                    modifier = Modifier,
                    onClick = onEditProfileClicked,
                    backGroundColor = Color(0xFFB3DDF8),
                    cornerRadius = 6.dp,
                    contentPadding = PaddingValues(horizontal = 15.dp, vertical = 5.dp),
                    enabled = true,
                    text = "프로필 편집",
                    textStyle = ModooTheme.typography.cap1_11_reg,
                    textColor = ModooTheme.color.Black
                )
            }


            Spacer(modifier = Modifier.width(26.dp))

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(
                    text = nickname,
                    style = ModooTheme.typography.head8_16_sb,
                    color = Color.Black
                )
                Text(
                    text = "$totalPayback 페이백 · ${teamSuccessCount}팀 성공",
                    style = ModooTheme.typography.body4_12_reg,
                    color = ModooTheme.color.Black
                )
            }
        }
    }
}


@Preview
@Composable
fun PreviewMypageProfileBox(){
    MyPageProfileBox(
        nickname = "활발한 새우",
        totalPayback = "44,000원",
        teamSuccessCount = 11,
        photoUri = "https://example.com/profile.jpg", // 또는 content:// uri
        onEditProfileClicked = { /* edit action */ }
    )

}
