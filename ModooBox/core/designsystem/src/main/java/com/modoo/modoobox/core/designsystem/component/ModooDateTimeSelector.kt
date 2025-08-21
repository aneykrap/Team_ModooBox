package com.modoo.modoobox.core.designsystem.component

import androidx.compose.runtime.Composable
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.layout.positionInParent
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.modoo.modoobox.core.designsystem.theme.ModooTheme

@Composable
fun ModooDateTimeSelector(
    modifier: Modifier = Modifier,
    year: Int,
    month: Int,
    day: Int,
    hour: Int,
    minute: Int,
    onYearClick: () -> Unit,
    onMonthClick: () -> Unit,
    onDayClick: () -> Unit,
    onTimeClick: () -> Unit
) {
    var selectedIndex by remember { mutableStateOf(1) }

    val indicatorWidth = 80.dp
    val indicatorXPositions = remember { mutableStateListOf(0f, 0f, 0f) }

    val indicatorOffset by animateDpAsState(
        targetValue = with(LocalDensity.current) {
            indicatorXPositions.getOrNull(selectedIndex)?.toDp() ?: 0.dp
        },
        label = "indicatorOffset"
    )


    Column(
        modifier = modifier
            .clip(RoundedCornerShape(8.dp))
            .background(ModooTheme.color.White)
            .border(
                width = 1.dp,
                color = ModooTheme.color.Gray2,
                shape = RoundedCornerShape(8.dp)
            )
            .padding(vertical = 16.dp, horizontal = 12.dp)
    ) {
        Box(
            modifier = Modifier
                .height(30.dp)
                .fillMaxWidth()
        ) {
            Row(
                horizontalArrangement = Arrangement.SpaceEvenly,
                modifier = Modifier.fillMaxWidth()
            ) {
                listOf(
                    "${year}년" to { onYearClick(); selectedIndex = 0 },
                    "${month}월" to { onMonthClick(); selectedIndex = 1 },
                    "${day}일" to { onDayClick(); selectedIndex = 2 }
                ).forEachIndexed { index, (label, onClick) ->
                    Text(
                        text = label,
                        style = ModooTheme.typography.body4_12_reg,
                        textAlign = TextAlign.Center,
                        modifier = Modifier
                            .weight(1f)
                            .clickable { onClick() }
                            .onGloballyPositioned {
                                val centerX = it.positionInParent().x + it.size.width / 2
                                indicatorXPositions[index] = centerX
                            }
                    )
                }
            }

            Box(
                modifier = Modifier
                    .offset(x = indicatorOffset - (indicatorWidth / 2))
                    .width(indicatorWidth)
                    .height(2.dp)
                    .background(ModooTheme.color.Blue3)
                    .align(Alignment.BottomStart)
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        Box(
            modifier = Modifier.fillMaxWidth(),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "${hour}시 ${minute}분",
                style = ModooTheme.typography.body4_12_reg,
                modifier = Modifier.clickable { onTimeClick() }
            )
        }
    }
}


@Preview
@Composable
private fun PreviewModooDateTimeSelector(){
    ModooDateTimeSelector(
        year = 2024,
        month = 4,
        day = 27,
        hour = 13,
        minute = 30,
        onYearClick = {},
        onMonthClick = {},
        onDayClick = {},
        onTimeClick = {}
    )
}
