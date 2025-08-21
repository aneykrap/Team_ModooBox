package com.modoo.modoobox.core.designsystem.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.modoo.modoobox.core.designsystem.R
import com.modoo.modoobox.core.designsystem.theme.ModooTheme
import kotlin.math.exp

@Composable
fun ModooExpectedTimeRow(
    modifier: Modifier = Modifier,
    expectedTime: String
){
    Row(verticalAlignment = Alignment.CenterVertically) {
        Image(
            imageVector = ImageVector.vectorResource(id = R.drawable.icon_calendar),
            contentDescription = "Expected Time",
            modifier = modifier.size(10.dp)
        )
        Spacer(modifier = modifier.width(3.dp))
        Text(
            text = expectedTime + " 예정",
            style = ModooTheme.typography.cap1_10_reg,
            color = ModooTheme.color.Blue5
        )
    }
}

@Preview
@Composable
fun PreviewModooExpectedTimeRow(){
    ModooExpectedTimeRow(
        modifier = Modifier,
        expectedTime = "25/04/21 오후 7시"
    )
}