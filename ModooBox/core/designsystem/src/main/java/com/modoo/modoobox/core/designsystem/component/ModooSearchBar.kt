package com.modoo.modoobox.core.designsystem.component

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.modoo.domain.model.AreaInfo
import com.modoo.modoobox.core.designsystem.theme.ModooTheme

sealed interface SearchBarStatus {
    data object Inactive : SearchBarStatus
    data object Focused : SearchBarStatus
    data object Active : SearchBarStatus
}

@Composable
fun ModooSearchBar(
    modifier: Modifier = Modifier,
    status: SearchBarStatus,
    value: String,
    onValueChange: (String) -> Unit,
    onFocusChanged: (Boolean) -> Unit,
    suggestions: List<AreaInfo> = emptyList(),
    onSuggestionClick: (AreaInfo) -> Unit = {},
    placeholder: String = "도시명을 입력하세요"
) {
    val focusManager = LocalFocusManager.current

    val borderColor = when (status) {
        is SearchBarStatus.Inactive -> Color(0xFF90CAF9)
        else -> Color(0xFF2196F3)
    }

    val textColor = when (status) {
        is SearchBarStatus.Inactive -> Color(0xFF9E9E9E)
        is SearchBarStatus.Focused -> Color(0xFF9E9E9E)
        else -> Color.Black
    }

    Column(modifier = modifier) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(8.dp))
                .border(2.dp, borderColor, RoundedCornerShape(8.dp))
                .background(Color(0xFFE3F2FD))
                .padding(horizontal = 12.dp, vertical = 10.dp)
        ) {
            BasicTextField(
                value = value,
                onValueChange = onValueChange,
                modifier = Modifier
                    .fillMaxWidth()
                    .onFocusChanged { onFocusChanged(it.isFocused) },
                textStyle = ModooTheme.typography.subtitle2_14_med.copy(color = textColor),
                singleLine = true,
                keyboardActions = KeyboardActions(
                    onDone = { focusManager.clearFocus() }
                ),
                decorationBox = { innerTextField ->
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxWidth().padding(horizontal = 4.dp, vertical = 2.dp)
                    ) {
                        Box(modifier = Modifier.weight(1f)) {
                            if (value.isEmpty()) {
                                Text(
                                    text = placeholder,
                                    style = ModooTheme.typography.body2_14_reg,
                                    color = ModooTheme.color.Gray5
                                )
                            }
                            innerTextField()
                        }

                        Icon(
                            imageVector = Icons.Default.Search,
                            contentDescription = "search",
                            tint = borderColor
                        )
                    }
                }
            )
        }

        if (suggestions.isNotEmpty() && status != SearchBarStatus.Inactive) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFFE3F2FD))
                    .clip(RoundedCornerShape(bottomStart = 8.dp, bottomEnd = 8.dp))
            ) {
                items(suggestions) { item ->
                    Text(
                        text = item.region_name,
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                onSuggestionClick(item)
                                focusManager.clearFocus()
                            }
                            .padding(12.dp),
                        color = Color.Black,
                        style = ModooTheme.typography.body4_12_reg
                    )
                    Divider()
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewModooSearchBar() {
    var text by remember { mutableStateOf("") }
    var status by remember { mutableStateOf<SearchBarStatus>(SearchBarStatus.Inactive) }

    val allLocations = listOf(
        AreaInfo(1, "서울특별시 도봉구 도봉동"),
        AreaInfo(2, "서울특별시 서대문구 대현동"),
        AreaInfo(3, "전라북도 해남군 화산면"),
        AreaInfo(4, "전라북도 해남군 송지면"),
        AreaInfo(5, "전라북도 해남군 화원면"),
    )

    val filtered = remember(text) {
        if (text.isBlank()) emptyList()
        else allLocations.filter { it.region_name.contains(text, ignoreCase = true) }
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        ModooSearchBar(
            value = text,
            status = status,
            suggestions = filtered,
            onValueChange = {
                text = it
                status = if (it.isEmpty()) SearchBarStatus.Focused else SearchBarStatus.Active
            },
            onFocusChanged = { focused ->
                status = when {
                    focused && text.isEmpty() -> SearchBarStatus.Focused
                    focused -> SearchBarStatus.Active
                    else -> SearchBarStatus.Inactive
                }
            },
            onSuggestionClick = {
            }
        )
    }
}

