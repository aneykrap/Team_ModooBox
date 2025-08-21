package com.modoo.modoobox.core.designsystem.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Divider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.modoo.modoobox.core.designsystem.R
import com.modoo.modoobox.core.designsystem.theme.ModooTheme

@Composable
fun ModooMyTeamRow(
    modifier: Modifier = Modifier,
    isPreserved: Boolean = false,
    teamAddress: String,
    remainingTime: String? = "",
    preservedDate: String? = "",
    currentPeople: Int,
    targetPeople: Int,
    onClicked: () -> Unit = {}
){
    Divider(color = ModooTheme.color.Gray2, thickness = 1.dp)
    Box(
        modifier = modifier
            .fillMaxWidth()
            .background(Color.White)
            .padding(horizontal = 17.dp, vertical = 20.dp)
            .clickable { if (!isPreserved) onClicked() }

    ){
        Box(
            modifier = Modifier.align(Alignment.CenterStart)
        ){
            Column(
                modifier = Modifier,
                verticalArrangement = Arrangement.spacedBy(4.dp),
                horizontalAlignment = Alignment.Start
            ){
                Text(
                    text = teamAddress,
                    style = ModooTheme.typography.head7_18_sb,
                    color = Color.Black
                )
                if (isPreserved) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Image(
                            imageVector = ImageVector.vectorResource(id = R.drawable.icon_calendar),
                            contentDescription = "Remaining Time",
                            modifier = Modifier.size(10.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "${preservedDate} 예정",
                            style = ModooTheme.typography.cap1_10_reg,
                            color = Color(0xFF2A6BA2)
                        )
                    }
                } else {
                    ModooRemainingTimeRow(
                        modifier = Modifier,
                        timeRemaining = remainingTime ?: ""
                    )
                }
            }

        }

        Box(
            modifier = Modifier.align(Alignment.CenterEnd)
        ){

            if (isPreserved) {
                Row(
                    modifier = Modifier,
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.End
                ){
                    Text(text = "개설 예정", style = ModooTheme.typography.head7_18_sb, color = Color.Black)
                    Spacer(modifier = Modifier.width(15.dp))
                }
            } else {
                Row(
                    modifier = Modifier,
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.End
                ){
                    Text(text = currentPeople.toString(), style = ModooTheme.typography.head7_18_sb, color = Color.Black)
                    Text(text = " / ", style = ModooTheme.typography.head7_18_sb, color = Color.Black)
                    Text(text = targetPeople.toString(), style = ModooTheme.typography.head7_18_sb, color = Color.Black)
                    Text(text = "명", style = ModooTheme.typography.head7_18_sb, color = Color.Black)
                    Spacer(modifier = Modifier.width(5.dp))
                    Image(
                        imageVector = ImageVector.vectorResource(id = R.drawable.icon_right_arrow),
                        contentDescription = "next",
                        modifier = modifier.size(18.dp)
                    )
                }
            }
        }
    }
}

@Preview
@Composable
fun PreviewModooMyTeamRow(){

    ModooMyTeamRow(
        modifier = Modifier,
        teamAddress = "강원도 춘천시 동산면",
        remainingTime = "01:49:10",
        currentPeople = 20,
        targetPeople = 10,
        onClicked = {}
    )

}