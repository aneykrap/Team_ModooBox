package com.modoo.modoobox.core.designsystem.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.modoo.modoobox.core.designsystem.R
import com.modoo.modoobox.core.designsystem.theme.ModooTheme

@Composable
fun ModooTextField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    modifier: Modifier = Modifier,
    focusRequester: FocusRequester,
    onClick: () -> Unit = {},
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(6.dp))
            .clickable(onClick = onClick)
            .background(
                shape = RoundedCornerShape(6.dp),
                color = ModooTheme.color.White
            )
            .border(
                shape = RoundedCornerShape(6.dp),
                width = 1.dp,
                color = ModooTheme.color.Gray3
            )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 6.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            BasicTextField(
                value = value,
                onValueChange = onValueChange,
                textStyle = ModooTheme.typography.subtitle2_14_med.copy(
                    color = ModooTheme.color.Black
                ),
                maxLines = 1,
                cursorBrush = SolidColor(ModooTheme.color.Gray7),
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = 8.dp)
                    .focusRequester(focusRequester),
                decorationBox = { innerTextField ->
                    Box(modifier = Modifier.fillMaxWidth()) {
                        if (value.isEmpty()) {
                            Text(
                                text = placeholder,
                                style = ModooTheme.typography.body2_14_reg,
                                color = ModooTheme.color.Gray5
                            )
                        }
                        innerTextField()
                    }
                }
            )

            if (value.isNotEmpty()) {
                Image(
                    imageVector = ImageVector.vectorResource(id = R.drawable.icon_clear_lightergray),
                    contentDescription = "Clear",
                    modifier = Modifier
                        .clickable { onValueChange("") }
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun PreviewModooTextField() {
    val focusRequester = remember { FocusRequester() }
    var text by remember { mutableStateOf("") }

    ModooTheme {
        ModooTextField(
            value = text,
            onValueChange = { text = it },
            placeholder = "장소를 검색해보세요",
            focusRequester = focusRequester,
            modifier = Modifier.padding(16.dp)
        )
    }
}
