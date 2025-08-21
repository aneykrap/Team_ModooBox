package com.modoo.modoobox.core.designsystem.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.ui.Alignment
import androidx.compose.material3.Text
import androidx.compose.foundation.layout.size
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import com.modoo.modoobox.core.designsystem.R
import com.modoo.modoobox.core.designsystem.theme.ModooTheme

@Composable
fun ModooPreservedTeamCard(
    modifier: Modifier = Modifier,
    location: String,
    timeRemaining: String,
    heartNumber: Int,
    currentPeople: Int,
    targetPeople: Int,
) {
    Box(
        modifier = modifier
            .background(Color(0xFFE6F5FF), shape = RoundedCornerShape(12.dp))
            .padding(12.dp)
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ){
            //지역 정보 Row
            Row(verticalAlignment = Alignment.CenterVertically) {
                Image(
                    imageVector = ImageVector.vectorResource(id = R.drawable.icon_location),
                    contentDescription = "Location",
                    modifier = Modifier.size(10.dp)
                )
                Spacer(modifier = Modifier.width(5.dp))
                Text(
                    text = location,
                    style = ModooTheme.typography.cap1_10_reg,
                    color = ModooTheme.color.Black
                )
            }

            // 개설 시간 정보 Row
            Row(verticalAlignment = Alignment.CenterVertically) {
                Image(
                    imageVector = ImageVector.vectorResource(id = R.drawable.icon_calendar),
                    contentDescription = "Remaining Time",
                    modifier = Modifier.size(10.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = timeRemaining,
                    style = ModooTheme.typography.cap1_10_reg,
                    color = Color(0xFF2A6BA2)
                )
            }

            Row(
                modifier = modifier.padding(horizontal = 35.dp),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "$currentPeople",
                    style = ModooTheme.typography.title1_24_b,
                    color = Color(0xFF1C91E6)
                )
                Text(
                    text = " / ${targetPeople}명",
                    style = ModooTheme.typography.subtitle2_14_med,
                    color = ModooTheme.color.Gray5
                )
            }
        }

        Box(
            modifier = Modifier.align(Alignment.TopEnd)
        ){
            Row(
                horizontalArrangement = Arrangement.End
            ){
                Image(
                    imageVector = ImageVector.vectorResource(id = R.drawable.icon_heart),
                    contentDescription = "Number of Heart",
                    modifier = Modifier.size(6.dp)
                )
                Spacer(modifier = Modifier.width(2.dp))
                Text(
                    text = heartNumber.toString(),
                    style = ModooTheme.typography.cap1_6_sb,
                    color = ModooTheme.color.Gray4
                )
            }
        }
    }
}


@Preview
@Composable
private fun PreviewModooPreservedTeamCard() {
    ModooTheme {
        ModooPreservedTeamCard(
            modifier = Modifier,
            location = "강원도 춘천시 동산면",
            timeRemaining = "내일 19:30 예정",
            heartNumber = 18,
            currentPeople = 14,
            targetPeople = 10
        )
    }
}