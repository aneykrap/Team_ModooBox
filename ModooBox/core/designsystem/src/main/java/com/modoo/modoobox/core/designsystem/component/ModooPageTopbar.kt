package com.modoo.modoobox.core.designsystem.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.modoo.modoobox.core.designsystem.R
import com.modoo.modoobox.core.designsystem.theme.ModooTheme

@Composable
fun ModooPageTopbar(
    modifier: Modifier = Modifier,
    pageTitle: String = "",
    backgroundColor: Color = ModooTheme.color.White,
    showLeadingIcon: Boolean,
    showTrailingIcon: Boolean = false,
    leadingIcon: @Composable () -> Unit = {},
    onLeadingIconClicked: () -> Unit = {},
    trailingIcon: @Composable () -> Unit = {},
    onTrailingIconClicked: () -> Unit = {}
){
    Column(
        modifier = modifier
            .fillMaxWidth()
            .height(115.dp)
            .background(backgroundColor)
            .padding(horizontal = 24.dp, vertical = 20.dp),
        verticalArrangement = Arrangement.Bottom
    ) {
        Row(
            modifier = Modifier,
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically,
        ){
            if(showLeadingIcon){
                Box(
                    modifier = modifier.clickable { onLeadingIconClicked() }.size(20.dp)
                ){
                    leadingIcon()
                }
            }
            Text(
                text = pageTitle,
                style = ModooTheme.typography.head5_22_sb,
                color = ModooTheme.color.Black,
                textAlign = if(showLeadingIcon) TextAlign.Center else TextAlign.Start,
                modifier = Modifier.weight(1f)
            )
            if(showTrailingIcon){
                Box(
                    modifier = modifier.clickable { onTrailingIconClicked() }
                ){
                    trailingIcon()
                }
            }
        }
    }
}


@Preview
@Composable
fun PreviewModooPageTopbar(){

    ModooPageTopbar(
        modifier = Modifier,
        pageTitle = "마이페이지",
        showLeadingIcon = true,
        leadingIcon = {
            Image(
                imageVector = ImageVector.vectorResource(id = R.drawable.icon_left_arrow),
                contentDescription = "back",
            )
        },
        onLeadingIconClicked = {}
    )
}

@Preview
@Composable
fun PreviewModooPageTopbar2(){

    ModooPageTopbar(
        modifier = Modifier,
        pageTitle = "뒤로가기 아이콘 없는 탑바",
        showLeadingIcon = false
    )
}

@Preview
@Composable
fun PreviewModooPageTopbar3(){

    ModooPageTopbar(
        modifier = Modifier,
        pageTitle = "둘다있는 탑바",
        backgroundColor = ModooTheme.color.Blue1,
        showLeadingIcon = true,
        showTrailingIcon = true,
        leadingIcon = {
            Image(
                imageVector = ImageVector.vectorResource(id = R.drawable.icon_left_arrow),
                contentDescription = "back",
            )
        },
        trailingIcon = {
            Image(
                imageVector = ImageVector.vectorResource(id = R.drawable.icon_left_arrow),
                contentDescription = "back",
            )
        }
    )
}