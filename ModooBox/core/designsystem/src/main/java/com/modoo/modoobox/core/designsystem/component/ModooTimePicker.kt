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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.modoo.modoobox.core.designsystem.theme.ModooTheme

@Composable
fun ModooTimePicker(
    modifier: Modifier = Modifier,
    selectedHour: Int,
    selectedMinute: Int,
    onHourChange: (Int) -> Unit,
    onMinuteChange: (Int) -> Unit,
    onDismiss: () -> Unit,
    onConfirm: () -> Unit
) {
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
            // 🔹 시간 선택 영역
            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // 시 선택
                ModooNumberPicker(
                    value = selectedHour,
                    start = 0,
                    endInclusive = 23,
                    step = 1,
                    onValueChange = onHourChange,
                    modifier = Modifier.weight(1f)
                )

                Text(":", style = ModooTheme.typography.body3_13_reg)

                // 분 선택
                ModooNumberPicker(
                    value = selectedMinute,
                    start = 0,
                    endInclusive = 55,
                    step = 5,
                    onValueChange = onMinuteChange,
                    modifier = Modifier.weight(1f)
                )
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
                        .background(Color(0xFFE0E0E0))
                        .padding(vertical = 12.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text("취소", color = Color.Black, style = ModooTheme.typography.subtitle2_14_med)
                }
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .clickable { onConfirm() }
                        .background(Color(0xFF41B3F1))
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
fun PreviewModooTimePicker() {
    var hour by remember { mutableStateOf(9) }
    var minute by remember { mutableStateOf(58) }

    Dialog(onDismissRequest = {}) {
        ModooTimePicker(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 35.dp),
            selectedHour = hour,
            selectedMinute = minute,
            onHourChange = { hour = it },
            onMinuteChange = { minute = it },
            onDismiss = { /* 닫기 로직 */ },
            onConfirm = { println("선택된 시간: $hour:$minute") }
        )
    }
}
