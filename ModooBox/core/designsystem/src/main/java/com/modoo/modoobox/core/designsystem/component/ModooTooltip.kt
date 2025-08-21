package com.modoo.modoobox.core.designsystem.component

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.material3.TooltipBox
import androidx.compose.material3.TooltipDefaults
import androidx.compose.material3.TooltipState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import com.modoo.modoobox.core.designsystem.R
import com.modoo.modoobox.core.designsystem.theme.ModooTheme

//content와 왼쪽 시작점이 같에 뜨도록 어케하지??

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ModooTooltip(
    modifier: Modifier = Modifier,
    backgroundColor: Color = Color(0xFFE6F5FF),
    description: String = "툴팁 내용",
    content: @Composable () -> Unit,
    tooltipState: TooltipState,
    onCloseClicked: () -> Unit = {},
) {
    TooltipBox(
        state = tooltipState,
        tooltip = {
            Column(horizontalAlignment = Alignment.Start) {
                Box(
                    modifier = Modifier
                        .background(backgroundColor, RoundedCornerShape(8.dp))
                        .padding(20.dp)
                ) {
                    Text(text = description, color = Color.Black)
                    Box(
                        modifier = Modifier.align(Alignment.TopEnd)
                    ){
                        Icon(
                            imageVector = ImageVector.vectorResource(R.drawable.icon_close_16),
                            contentDescription = "close",
                            tint = ModooTheme.color.Gray6,
                            modifier = Modifier.clickable {
                                onCloseClicked()
                            }
                        )
                    }
                }

                Canvas(
                    modifier = Modifier
                        .padding(start = 12.dp) // 🔸 꼬리 위치 (왼쪽 기준 맞추기)
                        .size(width = 20.dp, height = 15.dp)
                ) {
                    val path = Path().apply {
                        moveTo(0f, 0f)
                        lineTo(size.width / 2f, size.height)
                        lineTo(size.width, 0f)
                        close()
                    }
                    drawPath(path, color = backgroundColor)
                }
            }

        },
        content = {
            content()
        },
        positionProvider = TooltipDefaults.rememberPlainTooltipPositionProvider()
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
@Preview
fun PreviewModooTooltip() {
    val tooltipState = remember { TooltipState(initialIsVisible = true) }
    val coroutineScope = rememberCoroutineScope()

    // 툴팁 자동으로 보여주기 (프리뷰니까 임시로)
    LaunchedEffect(Unit) {
        coroutineScope.launch {
            tooltipState.show()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        ModooTooltip(
            tooltipState = tooltipState,
            description = "해당 팀에 이미 참여하셨어도, 동일 주소로 \n" +
                    "여러 건을 보내신다면 택배를 추가 등록할 수 있어요!\n" +
                    "단, 페이백은 팀 당 한 건으로 제한됩니다.",
            content = {
                Button(onClick = { coroutineScope.launch { tooltipState.show() } }) {
                    Text("이 버튼을 눌러봐")
                }
            },
            onCloseClicked = { tooltipState.dismiss() }
        )
    }
}