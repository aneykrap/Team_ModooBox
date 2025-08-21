package com.modoo.modoobox.core.designsystem.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.modoo.modoobox.core.designsystem.R
import com.modoo.modoobox.core.designsystem.theme.ModooTheme

@Composable
fun ModooStarredTownCard(
    modifier: Modifier = Modifier,
    townAddress: String = "전라북도\n군산시 옥도면"
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(6.dp))
            .background(color = Color(0xFFD7EDFC))
            .border(
                width = 1.dp,
                color = ModooTheme.color.Gray3,
                shape = RoundedCornerShape(6.dp)
            )
    ) {
        Image(
            imageVector = ImageVector.vectorResource(id = R.drawable.icon_close_16),
            contentDescription = "close button",
            modifier = Modifier
                .size(30.dp)
                .align(Alignment.TopEnd)
                .padding(top = 8.dp, end = 8.dp)
        )

        Text(
            text = townAddress,
            style = ModooTheme.typography.subtitle1_16_med,
            color = Color.Black,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .align(Alignment.Center)
                .padding(horizontal = 30.dp, vertical = 18.dp)
        )
    }
}



@Composable
fun ModooStarredTownGrid(
    modifier : Modifier = Modifier,
    columnSize : Int,
    townAddressList: Array<String>,
){
    LazyVerticalGrid(
        modifier = modifier.wrapContentHeight(),
        columns = GridCells.Fixed(columnSize),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        verticalArrangement = Arrangement.spacedBy(15.dp),
        userScrollEnabled = false
    ){
        items(townAddressList) { address ->

            ModooStarredTownCard(
                townAddress = address
            )
        }
    }
}


@Preview(showBackground = true)
@Composable
private fun PreviewModooStarredTownCard(){
    ModooStarredTownCard()
}

@Preview(showBackground = true)
@Composable
private fun PreviewModooStarredTownCardGrid(){

    val townList = arrayOf("전라북도\n군산시 옥도면", "전라북도\n해남군 화산면", "전라북도\n해남군 송지면", "전라북도\n해남군 화원면", "강원도\n춘천시 동산면")
    ModooStarredTownGrid(
        modifier = Modifier.padding(horizontal = 8.dp),
        columnSize = 2,
        townAddressList = townList
    )
}