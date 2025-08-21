package com.modoo.modoobox.core.designsystem.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.modoo.modoobox.core.designsystem.R

@Composable
fun ModooAddButton(
    modifier : Modifier = Modifier,
    onClick : () -> Unit = {},
    backgroundColor: Color = Color(0xFF41B3F1)
){
    Box(
        modifier = modifier
            .shadow(8.dp, shape = CircleShape, clip = false)
            .size(44.dp)
            .clip(CircleShape)
            .background(backgroundColor)
            .clickable {
                onClick()
            },
        contentAlignment = Alignment.Center
    ) {
        Image(
            imageVector = ImageVector.vectorResource(id = R.drawable.icon_add_24),
            contentDescription = "Add",
            modifier = Modifier.size(24.dp)
        )
    }
}

@Preview
@Composable
private fun PreviewModooAddButton() {
    Box(
        modifier = Modifier.fillMaxSize().background(color = Color.White)
    ){
        ModooAddButton()
    }
}
