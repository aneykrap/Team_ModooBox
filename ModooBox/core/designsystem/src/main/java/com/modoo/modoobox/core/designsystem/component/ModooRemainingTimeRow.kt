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
import androidx.compose.ui.unit.dp
import com.modoo.modoobox.core.designsystem.R
import com.modoo.modoobox.core.designsystem.theme.ModooTheme

@Composable
fun ModooRemainingTimeRow(
    modifier: Modifier = Modifier,
    timeRemaining: String
){
    Row(verticalAlignment = Alignment.CenterVertically) {
        Image(
            imageVector = ImageVector.vectorResource(id = R.drawable.icon_clock),
            contentDescription = "Remaining Time",
            modifier = modifier.size(10.dp)
        )
        Spacer(modifier = modifier.width(3.dp))
        Text(
            text = timeRemaining,
            style = ModooTheme.typography.cap1_10_reg,
            color = ModooTheme.color.Black
        )
    }
}