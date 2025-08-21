package com.modoo.modoobox.core.designsystem.component

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.modoo.domain.model.AreaInfo
import com.modoo.modoobox.core.designsystem.R
import com.modoo.modoobox.core.designsystem.theme.ModooTheme

@Composable
fun ModooAddedAreaRow(
    modifier: Modifier = Modifier,
    areaInfo: AreaInfo,
    onDismiss: (Int) -> Unit = {}
){

    Box(
        modifier = modifier
            .fillMaxWidth()
            .background(
                shape = RoundedCornerShape(8.dp),
                color = ModooTheme.color.Blue0
            )
            .border(
                shape = RoundedCornerShape(8.dp),
                width = 1.dp,
                color = ModooTheme.color.Blue3
            )
            .padding(11.dp)
    ){
        Text(
           text = areaInfo.region_name,
            style = ModooTheme.typography.subtitle2_14_med,
            color = ModooTheme.color.Black
        )
        Box(
            modifier = Modifier.align(alignment = Alignment.CenterEnd)
        ){
            Icon(
                imageVector = ImageVector.vectorResource(R.drawable.icon_close_16),
                contentDescription = "close",
                tint = ModooTheme.color.Gray7,
                modifier = Modifier.clickable { onDismiss(areaInfo.region_id) }
            )
        }
    }
}

@Preview
@Composable
private fun PreviewModooAddedAreaRow(){

    val dummyAreaInfo = AreaInfo(region_id = 1, region_name = "전라북도 해남군 화산면")
    ModooAddedAreaRow(
        modifier = Modifier,
        areaInfo = dummyAreaInfo,
        onDismiss = {}
    )
}