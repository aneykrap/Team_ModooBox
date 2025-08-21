package com.modoo.modoobox.core.designsystem.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.modoo.modoobox.core.designsystem.R
import com.modoo.modoobox.core.designsystem.theme.ModooTheme

@Composable
fun ModooTeamButton(){
    ModooButton(
        modifier = Modifier,
        cornerRadius = 4.dp,
        contentPadding = PaddingValues(horizontal = 8.dp, vertical = 4.dp),
        text = "team",
        textStyle = ModooTheme.typography.cap1_11_reg,
        textColor = ModooTheme.color.White,
    )
}

@Composable
fun ModooTeamInfoTopbar(
    modifier: Modifier = Modifier,
    teamAddress: String = "",
    remainingTime: String = "01:00:00"
){
    Column(
        modifier = modifier
            .fillMaxWidth()
            .height(135.dp)
            .background(Color.Transparent)
            .padding(horizontal = 20.dp, vertical = 15.dp),
        verticalArrangement = Arrangement.Bottom
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ){
            Spacer(modifier.weight(1f))
            Image(
                imageVector = ImageVector.vectorResource(id = R.drawable.icon_clock),
                contentDescription = "Remaining Time",
                modifier = Modifier.size(10.dp)
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
                text = remainingTime,
                style = ModooTheme.typography.cap1_11_reg,
                color = Color.Black
            )


        }
        Row(
            modifier = Modifier,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ){
            ModooTeamButton()
            Text(
                text = teamAddress,
                style = ModooTheme.typography.head5_22_sb,
                color = ModooTheme.color.Black
            )
        }
    }
}


@Preview
@Composable
fun PreviewModooTeamInfoTopbar(){

    ModooTeamInfoTopbar(
        modifier = Modifier,
        teamAddress = "전라북도 해남군 화산면",
        remainingTime = "01:59:59"
    )
}