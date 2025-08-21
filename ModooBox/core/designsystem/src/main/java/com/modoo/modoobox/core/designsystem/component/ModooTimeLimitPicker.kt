package com.modoo.modoobox.core.designsystem.component

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Divider
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.modoo.modoobox.core.designsystem.theme.ModooTheme

@Composable
fun HourMinutePicker(
    modifier: Modifier = Modifier,
    hour: Int,
    minute: Int,
    onHourChange: (Int) -> Unit,
    onMinuteChange: (Int) -> Unit,
) {
    val border = BorderStroke(1.dp, ModooTheme.color.Gray2)

    Box(
        modifier = modifier
            .fillMaxWidth()
            .background(color = ModooTheme.color.White)
            .border(border, RoundedCornerShape(12.dp))
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // 1. + 버튼
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Text(
                    text = "+",
                    style = ModooTheme.typography.body1_15_reg,
                    color = ModooTheme.color.Gray4,
                    modifier = Modifier
                        .padding(vertical = 7.dp, horizontal = 5.dp)
                        .clickable {
                        val next = if (hour == 23) 0 else hour + 1
                        onHourChange(next)
                        }
                )

                Text(text = "+",
                    style = ModooTheme.typography.body1_15_reg,
                    color = ModooTheme.color.Gray4,
                    modifier = Modifier
                        .padding(vertical = 7.dp, horizontal = 5.dp)
                        .clickable {
                        val next = if (minute == 55) 0 else minute + 5
                        onMinuteChange(next)
                    }
                )
            }

            // 2. 값 + 단위 영역 (디바이더 감싸기)
            Divider(color = Color.LightGray, thickness = 1.dp)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 12.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                TimeDisplayBlock(value = hour, unit = "시간")
                TimeDisplayBlock(value = minute, unit = "분")
            }
            Divider(color = Color.LightGray, thickness = 1.dp)

            // 3. - 버튼
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Text(
                    text = "-",
                    style = ModooTheme.typography.body1_15_reg,
                    color = ModooTheme.color.Gray4,
                    modifier = Modifier
                        .padding(vertical = 7.dp, horizontal = 5.dp)
                        .clickable {
                        val prev = if (hour == 0) 23 else hour - 1
                        onHourChange(prev)
                        }
                    )

                Text(
                    text = "-",
                    style = ModooTheme.typography.body1_15_reg,
                    color = ModooTheme.color.Gray4,
                    modifier = Modifier
                        .padding(vertical = 7.dp, horizontal = 5.dp)
                        .clickable {
                        val prev = if (minute == 0) 55 else minute - 5
                        onMinuteChange(prev)
                    }
                )
            }
        }
    }
}

@Composable
private fun TimeDisplayBlock(value: Int, unit: String) {
    Row(
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = value.toString(),
            style = ModooTheme.typography.body4_12_reg,
            color = ModooTheme.color.Black
        )
        Spacer(modifier = Modifier.width(4.dp))
        Text(
            text = unit,
            style = ModooTheme.typography.body4_12_reg,
            color = ModooTheme.color.Gray6
        )
    }
}



@Preview
@Composable
private fun PreviewModooTimeLimitPicker(){
    var hour by remember { mutableStateOf(6) }
    var minute by remember { mutableStateOf(30) }

    Column(
        modifier = Modifier.padding(90.dp).fillMaxWidth()
    ){
        HourMinutePicker(
            hour = hour,
            minute = minute,
            onHourChange = { hour = it },
            onMinuteChange = { minute = it }
        )
    }
}