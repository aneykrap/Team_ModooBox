package com.modoo.modoobox.core.designsystem.component

import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.snapping.rememberSnapFlingBehavior
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.Divider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.modoo.modoobox.core.designsystem.theme.ModooTheme

@Composable
fun ModooNumberPicker(
    value: Int,
    start: Int,
    endInclusive: Int,
    step: Int = 1, // 기본은 1단위, 분 피커는 5단위로 넘기면 됨
    onValueChange: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val items = remember(start, endInclusive, step) {
        (start..endInclusive step step).toList()
    }

    val listState = rememberLazyListState()

    val centerIndex by remember {
        derivedStateOf {
            val firstIndex = listState.firstVisibleItemIndex
            val offset = listState.firstVisibleItemScrollOffset
            if (offset > 50) firstIndex + 1 else firstIndex
        }
    }

    Box(
        modifier = modifier.height(100.dp).padding(vertical = 12.dp, horizontal = 12.dp),
        contentAlignment = Alignment.Center
    ) {
        LazyColumn(
            state = listState,
            flingBehavior = rememberSnapFlingBehavior(lazyListState = listState),
            modifier = Modifier,
            contentPadding = PaddingValues(vertical = 20.dp, horizontal = 12.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            itemsIndexed(items) { index, item ->
                val isSelected = index == centerIndex
                Text(
                    text = item.toString().padStart(2, '0'),
                    modifier = Modifier
                        .padding(vertical = 6.dp),
                    textAlign = TextAlign.Center,
                    style = ModooTheme.typography.body3_13_reg,
                    color = if (isSelected) Color.Black else Color.LightGray
                )
            }
        }

        // 🔹 기준선
        Column() {
            Spacer(modifier = Modifier.weight(1f))
            Divider(
                color = Color(0xFF41B3F1),
                thickness = 1.dp,
                modifier = Modifier
                    .width(40.dp)
                    .align(Alignment.CenterHorizontally)
            )
            Spacer(modifier = Modifier.height(24.dp))
            Divider(
                color = Color(0xFF41B3F1),
                thickness = 1.dp,
                modifier = Modifier
                    .width(40.dp)
                    .align(Alignment.CenterHorizontally)
            )
            Spacer(modifier = Modifier.weight(1f))
        }
    }

    // 🔄 선택된 값 변경 콜백
    LaunchedEffect(centerIndex) {
        if (centerIndex in items.indices) {
            onValueChange(items[centerIndex])
        }
    }
}


@Preview(showBackground = true)
@Composable
fun PreviewModooNumberTime() {
    var selectedHour by remember { mutableStateOf(12) }

    ModooNumberPicker(
        value = selectedHour,
        start = 0,
        endInclusive = 23,
        step = 1,
        onValueChange = { selectedHour = it }
    )
}

@Preview(showBackground = true)
@Composable
fun PreviewModooNumberMinute() {
    var selectedMinute by remember { mutableStateOf(30) }


    ModooNumberPicker(
        value = selectedMinute,
        start = 0,
        endInclusive = 55,
        step = 5,
        onValueChange = { selectedMinute = it }
    )
}

