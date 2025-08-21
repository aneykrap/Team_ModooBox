package com.modoo.modoobox.navigation.modooNavbar

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.util.fastForEach
import com.modoo.modoobox.core.designsystem.theme.ModooTheme

@Composable
fun ModooNavigationBar(
    modifier: Modifier = Modifier,
    selectedItem: ModooNavType = ModooNavType.SEARCH,
    onItemClick: (ModooNavType) -> Unit = {}
) {
    Column(
        modifier = modifier
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
        ) {
            ModooNavType.entries.fastForEach {
                ModooNavbarItem(
                    type = it,
                    isSelected = selectedItem == it,
                    modifier = Modifier.weight(1f).clickable {
                        onItemClick(it)
                    }
                )
            }
        }
        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Composable
private fun ModooNavbarItem(
    type: ModooNavType,
    isSelected: Boolean,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            modifier = Modifier.padding(top = 8.dp),
            imageVector = ImageVector.vectorResource(
                if (isSelected) type.selectedIconRes else type.unselectedIconRes),
            contentDescription = type.titleRes,
            tint = ModooTheme.color.Black
        )
        Text(
            modifier = Modifier.padding(top = 4.dp),
            text = type.titleRes,
            style = ModooTheme.typography.body4_12_reg,
            color = ModooTheme.color.Black
        )
    }
}

@Preview
@Composable
fun PreviewModooNavigationBar() {
    ModooNavigationBar(
        modifier = Modifier
            .fillMaxWidth()
            .background(color = ModooTheme.color.Blue1)
    )
}