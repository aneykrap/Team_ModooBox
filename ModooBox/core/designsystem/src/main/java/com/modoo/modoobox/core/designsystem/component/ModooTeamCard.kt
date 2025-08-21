package com.modoo.modoobox.core.designsystem.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.ui.Alignment
import androidx.compose.material3.Text
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import com.modoo.modoobox.core.designsystem.R
import com.modoo.modoobox.core.designsystem.theme.ModooTheme

@Composable
fun ModooTeamCard(
    modifier: Modifier = Modifier,
    isOpened: Boolean = true,
    location: String,
    timeRemaining: String = "",
    expectedOpenTime: String = "",
    currentPeople: Int = 0,
    targetPeople: Int,
    favoriteCount: Int = 0,
    isFavorite: Boolean = false,
    onFavoriteClick: () -> Unit = {},
    onFavoriteCancel: () -> Unit = {},
    onTeamCardClick: () -> Unit = {},
) {
    Box(
        modifier = modifier
            .background(color = ModooTheme.color.Blue1, shape = RoundedCornerShape(12.dp))
            .clickable { onTeamCardClick() }
            .padding(12.dp)
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Column(
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ){

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.weight(1f)
                    ) {
                        Image(
                            imageVector = ImageVector.vectorResource(id = R.drawable.icon_location),
                            contentDescription = "Location",
                            modifier = Modifier.size(10.dp)
                        )
                        Spacer(modifier = Modifier.width(3.dp))
                        Text(
                            text = location,
                            style = ModooTheme.typography.cap1_10_reg,
                            color = ModooTheme.color.Black
                        )
                    }

                    //예약된 팀인 경우 하트(찜) 버튼 보이기
                    if (!isOpened) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(2.dp),
                            modifier = Modifier.clickable { if (isFavorite) onFavoriteCancel() else onFavoriteClick() }
                        ) {
                            Icon(
                                imageVector = ImageVector.vectorResource(id = R.drawable.icon_heart),
                                contentDescription = "Favorite",
                                modifier = Modifier.size(8.dp),
                                tint = if (isFavorite) Color.Red else ModooTheme.color.Gray4
                            )
                            Text(
                                text = favoriteCount.toString(),
                                style = ModooTheme.typography.cap1_7_reg,
                                color = ModooTheme.color.Gray7
                            )
                        }
                    }
                }
                
                //열린 팀인 경우 흘러가는 시간 보이기
                if (isOpened){
                    ModooRemainingTimeRow(modifier = modifier, timeRemaining = timeRemaining)
                } else {

                    //예약된 팀인 경우 개설 예정 시간 보이기
                    ModooExpectedTimeRow(modifier = modifier, expectedTime = expectedOpenTime)
                }

            }


            Row(
                modifier = modifier.fillMaxWidth(),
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
    }
}

@Preview
@Composable
private fun PreviewModooTeamCard() {
    ModooTheme {
        ModooTeamCard(
            modifier = Modifier,
            isOpened = true,
            location = "강원도 춘천시 동산면",
            timeRemaining = "01:49:10",
            currentPeople = 14,
            targetPeople = 10
        )
    }
}

@Preview
@Composable
private fun PreviewModooTeamCard2() {
    var isFavorite by remember { mutableStateOf(false) }
    var favoriteCount by remember { mutableStateOf(18) }


    ModooTheme {
        ModooTeamCard(
            modifier = Modifier,
            isOpened = false,
            location = "강원도 춘천시 동산면",
            expectedOpenTime = "25/04/21 오후 7시",
            targetPeople = 10,
            favoriteCount = favoriteCount,
            isFavorite = isFavorite,
            onFavoriteClick = {
                isFavorite = !isFavorite
                favoriteCount += if (isFavorite) 1 else -1
            }
        )
    }
}