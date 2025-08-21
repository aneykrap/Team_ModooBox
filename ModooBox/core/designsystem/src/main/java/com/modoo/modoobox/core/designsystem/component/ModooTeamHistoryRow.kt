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
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.modoo.modoobox.core.designsystem.R
import com.modoo.modoobox.core.designsystem.theme.ModooTheme

@Composable
fun ModooTeamHistoryRow(
    modifier: Modifier = Modifier,
    teamAddress: String,
    joinedDate: String,
    currentPeople: Int,
    targetPeople: Int,
    payback: Int? = 0,
    onClicked: () -> Unit = {}
){
    Box(
        modifier = modifier
            .fillMaxWidth()
            .background(Color.White)
            .padding(horizontal = 17.dp, vertical = 24.dp)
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
                Text(
                    text = "$joinedDate 참여",
                    style = ModooTheme.typography.cap1_11_reg,
                    color = ModooTheme.color.Gray3
                )
            }

        }

        Box(
            modifier = Modifier.align(Alignment.CenterEnd)
        ){
            Column(
                modifier = Modifier,
                verticalArrangement = Arrangement.spacedBy(4.dp),
                horizontalAlignment = Alignment.Start
            ){
                Row(
                    modifier = Modifier,
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.End
                ){
                    Text(text = currentPeople.toString(), style = ModooTheme.typography.head6_20_sb, color = Color.Black)
                    Text(text = " / ", style = ModooTheme.typography.head6_20_sb, color = Color.Black)
                    Text(text = targetPeople.toString(), style = ModooTheme.typography.head6_20_sb, color = Color.Black)
                    Text(text = "명", style = ModooTheme.typography.head6_20_sb, color = Color.Black)
                    Spacer(modifier = Modifier.width(15.dp))
                    Image(
                        imageVector = ImageVector.vectorResource(id = R.drawable.icon_right_arrow),
                        contentDescription = "next",
                        modifier = modifier.size(20.dp).clickable { onClicked() }
                    )
                }
                
                if (payback != 0){
                    Text(
                        text = "${payback}원 페이백",
                        style = ModooTheme.typography.cap1_11_reg,
                        color = Color(0xFF4375FF)
                    )
                }

            }

        }
    }
}

@Preview
@Composable
fun PreviewModooTeamHistoryRow(){

    ModooTeamHistoryRow(
        modifier = Modifier,
        teamAddress = "강원도 춘천시 동산면",
        joinedDate = "2024년 4월 19일",
        currentPeople = 20,
        targetPeople = 10,
        payback = 6000,
        onClicked = {}
    )
}

@Preview
@Composable
fun PreviewModooTeamHistoryRow2(){

    ModooTeamHistoryRow(
        modifier = Modifier,
        teamAddress = "강원도 춘천시 동산면",
        joinedDate = "2024년 4월 19일",
        currentPeople = 20,
        targetPeople = 10,
        onClicked = {}
    )
}