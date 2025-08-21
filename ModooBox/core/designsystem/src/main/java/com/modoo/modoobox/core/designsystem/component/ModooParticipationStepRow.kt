package com.modoo.modoobox.core.designsystem.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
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
fun ParticipationStepRow(
    peopleCount: Int,
    description: String,
    isChecked: Boolean
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 10.dp),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "${peopleCount}명",
            style = ModooTheme.typography.head6_20_sb,
            color = ModooTheme.color.Blue6
        )
        Text(
            modifier = Modifier.weight(1f),
            text = description,
            style = ModooTheme.typography.head8_16_sb,
            color = ModooTheme.color.Black
        )
        Image(
            imageVector = ImageVector.vectorResource(
                id = if (isChecked) R.drawable.icon_checked else R.drawable.icon_unchecked
            ),
            contentDescription = if (isChecked) "Checked" else "Unchecked",
            modifier = Modifier.size(15.dp)
        )
    }
}