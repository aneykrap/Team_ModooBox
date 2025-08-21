package com.modoo.modoobox.core.designsystem.component

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.modoo.modoobox.core.designsystem.theme.ModooTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ModooDropdown(
    modifier: Modifier = Modifier,
    options: List<String>,
    selectedOption: String,
    onOptionSelected: (String) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = !expanded },
        modifier = modifier
    ) {
        // 트리거 버튼
        Box(
            modifier = Modifier
                .menuAnchor() // 필수!
                .clip(RoundedCornerShape(8.dp))
                .background(Color(0xFFE6F5FF))
                .border(1.dp, Color.Gray, RoundedCornerShape(8.dp))
                .padding(horizontal = 16.dp, vertical = 12.dp)
                .fillMaxWidth()
                .clickable { expanded = true },
            contentAlignment = Alignment.CenterStart
        ) {
            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = selectedOption,
                    style = ModooTheme.typography.body1_15_reg,
                    color = Color.Black)
                Icon(
                    imageVector = Icons.Default.ArrowDropDown,
                    contentDescription = null
                )
            }
        }

        // 드롭다운 메뉴
        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            options.forEach { item ->
                DropdownMenuItem(
                    text = { Text(item) },
                    onClick = {
                        onOptionSelected(item)
                        expanded = false
                    }
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewModooDropdown() {
    var selected by remember { mutableStateOf("도/광역시") }
    val options = listOf("서울특별시", "부산광역시", "대구광역시")

    ModooDropdown(
        options = options,
        selectedOption = selected,
        onOptionSelected = { selected = it },
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    )
}

@Preview
@Composable
fun PreviewModooDropdownRow(){
    var citySelected by remember { mutableStateOf("도/광역시") }
    var provinceSelected by remember { mutableStateOf("시/군/구") }
    var townSelected by remember { mutableStateOf("읍/면/동") }

    val cityOptions = listOf("서울특별시", "부산광역시", "대구광역시")
    val provinceOptions = listOf("도봉구", "서대문구", "중랑구", "구로구")
    val townOptions = listOf("도봉동", "망우동", "대현동", "구로동")

    Row(
        horizontalArrangement = Arrangement.SpaceBetween,
        modifier = Modifier.fillMaxWidth()
    ){
        ModooDropdown(
            options = cityOptions,
            selectedOption = citySelected,
            onOptionSelected = { citySelected = it },
            modifier = Modifier.weight(1f).padding(6.dp)
        )
        ModooDropdown(
            options = provinceOptions,
            selectedOption = provinceSelected,
            onOptionSelected = { provinceSelected = it },
            modifier = Modifier.weight(1f).padding(6.dp)
        )
        ModooDropdown(
            options = townOptions,
            selectedOption = townSelected,
            onOptionSelected = { townSelected = it },
            modifier = Modifier.weight(1f).padding(6.dp)
        )

    }
}

