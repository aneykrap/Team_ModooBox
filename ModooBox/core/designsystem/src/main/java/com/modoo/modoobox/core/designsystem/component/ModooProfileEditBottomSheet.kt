package com.modoo.modoobox.core.designsystem.component

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.modoo.modoobox.core.designsystem.theme.ModooTheme
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.ModalBottomSheetDefaults
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import com.modoo.modoobox.core.designsystem.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ModooProfileEditBottomSheet(
    nickname: String,
    onNicknameChange: (String) -> Unit,
    onProfileClicked: () -> Unit,
    onSaveClicked: () -> Unit,
    onDismissRequest: () -> Unit,
    photoUri: String
) {
    ModalBottomSheet(
        onDismissRequest = onDismissRequest,
        containerColor = ModooTheme.color.White,
        shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
        dragHandle = null
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.TopEnd
            ) {
                Icon(
                    imageVector = Icons.Default.Close,
                    contentDescription = "Close dialog",
                    tint = Color.Black,
                    modifier = Modifier
                        .size(24.dp)
                        .clickable { onDismissRequest() }
                )
            }

            // 제목
            Text(
                text = "프로필 편집",
                style = ModooTheme.typography.head6_20_sb,
                color = Color.Black
            )

            Spacer(modifier = Modifier.height(20.dp))

            // 프로필 사진 + 편집 아이콘
            Box(
                modifier = Modifier
                    .size(120.dp),
                contentAlignment = Alignment.Center
            ) {
                ProfilePhotoBox(
                    modifier = Modifier
                        .fillMaxSize()
                        .align(Alignment.Center),
                    photoUri = photoUri
                )
                Icon(
                    imageVector = ImageVector.vectorResource(R.drawable.image_profile_edit_button),
                    contentDescription = "Profile edit icon",
                    tint = Color.Unspecified,
                    modifier = Modifier
                        .align(alignment = Alignment.BottomEnd)
                        .size(28.dp)
                        .clickable { onProfileClicked() }
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "프로필 사진 수정",
                style = ModooTheme.typography.subtitle2_14_med,
                color = ModooTheme.color.Blue6,
                modifier = Modifier.clickable { onProfileClicked() }
            )

            Spacer(modifier = Modifier.height(24.dp))

            // 닉네임 필드
            Text(
                text = "닉네임",
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 5.dp, bottom = 6.dp),
                style = ModooTheme.typography.body2_14_reg,
                color = ModooTheme.color.Gray7
            )

            val focusRequester = remember { FocusRequester() }

            ModooTextField(
                value = nickname,
                onValueChange = onNicknameChange,
                placeholder = "닉네임을 입력하세요",
                focusRequester = focusRequester
            )

            Spacer(modifier = Modifier.height(32.dp))

            // 저장 버튼
            ModooButton(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp),
                onClick = onSaveClicked,
                backGroundColor = ModooTheme.color.Blue3,
                cornerRadius = 8.dp,
                contentPadding = PaddingValues(),
                enabled = true,
                text = "저장",
                textStyle = ModooTheme.typography.title3_18_b,
                textColor = Color.White
            )

            Spacer(modifier = Modifier.height(60.dp)) // 하단 여백
        }
    }
}

@Preview
@Composable
private fun PreivewModooProfileEditBottomSheet(){
    var nickname by remember { mutableStateOf("활발한 새우") }

    ModooTheme {
        ModooProfileEditBottomSheet(
            nickname = nickname,
            onNicknameChange = { nickname = it },
            onProfileClicked = { /* 사진 변경 클릭 */ },
            onSaveClicked = { /* 저장 클릭 */ },
            onDismissRequest = { /* 닫기 클릭 */ },
            photoUri = "https://example.com/profile.jpg" // 또는 content://...
        )
    }
}
