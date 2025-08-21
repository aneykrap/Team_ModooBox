package com.modoo.modoobox.feature.signin.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.modoo.modoobox.core.designsystem.theme.ModooTheme
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.navigation.compose.hiltViewModel
import com.modoo.modoobox.core.designsystem.R
import com.modoo.modoobox.core.designsystem.component.KakaoLoginButton
import com.modoo.modoobox.feature.signin.LoginState
import com.modoo.modoobox.feature.signin.SignInViewModel

@Composable
fun SignInScreen(
    modifier: Modifier = Modifier,
    viewModel: SignInViewModel = hiltViewModel(),
    onNavigateToOnboarding: () -> Unit = {},
    onNavigateToSearch: () -> Unit = {}
){

    val context = LocalContext.current
    val state by viewModel.loginState.collectAsState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(color = ModooTheme.color.Blue3)
            .padding(horizontal = 16.dp, vertical = 60.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ){

        Box(
            modifier = Modifier.weight(1f),
            contentAlignment = Alignment.Center
        ){
            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ){
                Image(
                    painter = painterResource(id = R.drawable.splash_white_box),
                    modifier = Modifier
                        .size(width = 120.dp, height = 120.dp)
                        .padding(bottom = 15.dp),
                    contentDescription = "splash white box"
                )
                Text(
                    text = "모두의택배",
                    style = ModooTheme.typography.head1_32_sb,
                    color = ModooTheme.color.White
                )

            }


        }

        KakaoLoginButton(
            modifier = Modifier.fillMaxWidth(),
            onClick = { viewModel.loginWithKakao(context) },
        )

        when (state) {
            is LoginState.SuccessGoMain -> {
                onNavigateToSearch()
            }
            is LoginState.SuccessGoOnboarding -> {
                onNavigateToOnboarding()
            }
            else -> {

            }
        }
    }
}

@Preview
@Composable
private fun PreviewSignInScreen(){
    SignInScreen(
        modifier = Modifier,
        onNavigateToOnboarding = {},
        onNavigateToSearch = {}
    )
}