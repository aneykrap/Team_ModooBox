package com.modoo.modoobox.core.designsystem.component

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.modoo.modoobox.core.designsystem.theme.ModooTheme

@Composable
fun ModooDatePicker(
    modifier: Modifier = Modifier,
    selectedMonth: Int,
    selectedDay: Int,
    availableDates: List<Pair<Int, Int>>,
    onDateChange: (Int, Int) -> Unit,
    onDismiss: () -> Unit,
    onConfirm: () -> Unit
){
    val availableMonths = availableDates.map { it.first }.distinct()
    val availableDays = availableDates.filter { it.first == selectedMonth }.map { it.second }

    Surface(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .background(Color.White),
        tonalElevation = 2.dp,
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // 🔹 날짜 선택 영역
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // 고정 년도 텍스트
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier.weight(0.8f)
                ) {
                    Text(
                        text = "2025년",
                        style = ModooTheme.typography.body3_13_reg,
                        color = Color.Black
                    )
                }

                Row(
                    modifier = Modifier.weight(1f),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ){
                    // 월 선택
                    ModooNumberPicker(
                        value = selectedMonth,
                        start = availableMonths.first(),
                        endInclusive = availableMonths.last(),
                        step = 1,
                        onValueChange = {
                            onDateChange(it, availableDays.firstOrNull() ?: 1)
                        }
                    )
                    Text(
                        text = "월",
                        style = ModooTheme.typography.body3_13_reg,
                        color = ModooTheme.color.Black
                    )
                }

                Row(
                    modifier = Modifier.weight(1f),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ){
                    // 일 선택
                    ModooNumberPicker(
                        value = selectedDay,
                        start = availableDays.firstOrNull() ?: 1,
                        endInclusive = availableDays.lastOrNull() ?: 31,
                        step = 1,
                        onValueChange = { onDateChange(selectedMonth, it) }
                    )
                    Text(
                        text = "일",
                        style = ModooTheme.typography.body3_13_reg,
                        color = ModooTheme.color.Black
                    )
                }
            }

            // 🔹 버튼 영역
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(1.dp)
            ) {
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .clickable { onDismiss() }
                        .background(ModooTheme.color.Gray2)
                        .padding(vertical = 12.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text("취소", color = Color.Black, style = ModooTheme.typography.subtitle2_14_med)
                }
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .clickable { onConfirm() }
                        .background(ModooTheme.color.Blue3)
                        .padding(vertical = 12.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text("완료", color = Color.White, style = ModooTheme.typography.subtitle2_14_med)
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewModooDatePicker() {
    var month by remember { mutableStateOf(4) }
    var day by remember { mutableStateOf(21) }

    // 오늘부터 7일 간의 날짜 예시 (예: 4월 21일 ~ 4월 27일)
    val availableDates = listOf(
        4 to 21,
        4 to 22,
        4 to 23,
        4 to 24,
        4 to 25,
        4 to 26,
        4 to 27
    )

    Dialog(onDismissRequest = {}) {
        ModooDatePicker(
            modifier = Modifier.padding(horizontal = 35.dp),
            selectedMonth = month,
            selectedDay = day,
            availableDates = availableDates,
            onDateChange = { m, d ->
                month = m
                day = d
            },
            onDismiss = { println("닫기") },
            onConfirm = { println("선택 날짜: 2025년 ${month}월 ${day}일") },
        )
    }
}

