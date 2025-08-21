package com.modoo.modoobox.feature.onboarding.composable

import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.modoo.modoobox.core.designsystem.theme.ModooTheme
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp
import com.modoo.modoobox.core.designsystem.component.ModooBottomNextRow
import com.modoo.modoobox.core.designsystem.component.ModooPageTopbar
import androidx.compose.material3.Text
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.style.TextAlign
import androidx.hilt.navigation.compose.hiltViewModel
import com.modoo.domain.model.AreaInfo
import com.modoo.modoobox.core.designsystem.R
import com.modoo.modoobox.core.designsystem.component.ModooAddedAreaRow
import com.modoo.modoobox.core.designsystem.component.ModooAreaAddBar
import com.modoo.modoobox.core.designsystem.component.ModooTwoButtonDialog
import com.modoo.modoobox.core.utils.feature.permission.hasNotificationPermission
import com.modoo.modoobox.feature.onboarding.OnboardingScreenSideEffect
import com.modoo.modoobox.feature.onboarding.OnboardingScreenState
import com.modoo.modoobox.feature.onboarding.OnboardingViewModel
import org.orbitmvi.orbit.compose.collectAsState
import org.orbitmvi.orbit.compose.collectSideEffect

@Composable
fun OnboardingContainer(
    modifier: Modifier = Modifier,
    viewModel: OnboardingViewModel = hiltViewModel(),
    navigateToNextPage: () -> Unit = {}
){
    val state = viewModel.collectAsState().value

    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        if (isGranted) {
            viewModel.updateUserInterestAreas()
        } else {

        }
    }

    OnboardingScreen(
        modifier = modifier,
        screenState = state,
        onTextChanged = viewModel::updateText,
        onFocusChanged = viewModel::updateFocus,
        onSuggestionClicked = viewModel::selectSuggestion,
        onRegisterClicked = viewModel::registerAddress,
        onAddressDismiss = viewModel::removeAddress,
        onUpdateInterestArea = viewModel::updateUserInterestAreas,
        onShowPermissionDialog = viewModel::showPermissionDialog,
    )

    //사이드이펙트 (토스트나 다이얼로그 등) 처리가 필요하면 컨테이너에서 작업
    viewModel.collectSideEffect {  sideEffect ->
        when(sideEffect) {
            is OnboardingScreenSideEffect.NavigateToNextPage -> {
                navigateToNextPage()
            }
        }
    }

    if (state.showPermissionDialog) {
        ModooTwoButtonDialog(
            title = "권한 설정",
            content = "모두의택배 (이)가 내 기기에 알림을\n보내도록 허용할까요?",
            leftButtonContent = "거부하기",
            rightButtonContent = "허용하기",
            onDismissRequest = { viewModel.hidePermissionDialog() },
            onClickLeft = {
                viewModel.hidePermissionDialog()
            },
            onClickRight = {
                viewModel.hidePermissionDialog()
                permissionLauncher.launch(android.Manifest.permission.POST_NOTIFICATIONS)
            }
        )
    }
}

@Composable
fun OnboardingScreen(
    modifier: Modifier = Modifier,
    screenState: OnboardingScreenState,
    onTextChanged: (String) -> Unit,
    onFocusChanged: (Boolean) -> Unit,
    onSuggestionClicked: (AreaInfo) -> Unit,
    onRegisterClicked: () -> Unit,
    onAddressDismiss: (Int) -> Unit,
    onUpdateInterestArea: () -> Unit,
    onShowPermissionDialog: () -> Unit = {}
){

    val context = LocalContext.current
    val activity = context as ComponentActivity

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(color = ModooTheme.color.White)
    ){
        ModooPageTopbar(
            modifier = Modifier,
            pageTitle = "",
            showLeadingIcon = false
        )

        Column(
            modifier = Modifier
                .weight(1f)
                .padding(horizontal = 15.dp, vertical = 0.dp)
        ){
            //페이지별 내용물 작성
            Text(
                text = "알림 받을 물류취약지역 설정하기",
                style = ModooTheme.typography.head6_20_sb,
                color = ModooTheme.color.Black
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "등록한 지역에 팀이 생성되면 푸시 알림을 보내드려요.\n관심 지역은 최대 5개까지 등록 가능해요.",
                style = ModooTheme.typography.subtitle2_14_med,
                color = ModooTheme.color.Black
            )

            Spacer(modifier = Modifier.height(31.dp))
            ModooAreaAddBar(
                value = screenState.text,
                status = screenState.status,
                suggestions = screenState.allLocations,
                onValueChange = onTextChanged,
                onFocusChanged = onFocusChanged,
                onSuggestionClick = onSuggestionClicked,
                onAddClick = onRegisterClicked,
                modifier = Modifier.padding(top = 15.dp)
            )

            if (screenState.registeredAreas.isEmpty()) {
                Column(
                    modifier = Modifier.weight(1f).fillMaxWidth(),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ){
                    Text(
                        text = "등록된 지역이 없습니다.",
                        style = ModooTheme.typography.body1_15_reg,
                        color = ModooTheme.color.Gray6,
                        textAlign = TextAlign.Center,
                    )
                }
            } else {
                Column(
                    modifier = Modifier.weight(1f).fillMaxWidth(),
                    verticalArrangement = Arrangement.Top,
                    horizontalAlignment = Alignment.CenterHorizontally
                ){
                    Spacer(modifier = Modifier.height(40.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth()
                    ){
                        Spacer(modifier = Modifier.weight(1f))
                        Text(
                            text = "${screenState.registeredAreas.size}/5",
                            style = ModooTheme.typography.body3_13_reg,
                            color = ModooTheme.color.Gray4,
                            textAlign = TextAlign.Right,
                            modifier = Modifier.padding(end = 3.dp, bottom = 5.dp)
                        )
                    }
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        screenState.registeredAreas.forEach { address ->
                            ModooAddedAreaRow(
                                areaInfo = address,
                                onDismiss = onAddressDismiss
                            )
                        }
                    }

                }
            }
        }

        if (screenState.registeredAreas.isEmpty()){
            Row(
                modifier = Modifier.fillMaxWidth().padding(bottom = 3.dp),
                horizontalArrangement = Arrangement.Center
            ){
                Icon(
                    imageVector = ImageVector.vectorResource(R.drawable.icon_red_alert),
                    contentDescription = "alert",
                    tint = Color.Red
                )
                Spacer(modifier = Modifier.width(2.dp))
                Text(
                    text = "지역을 1개 이상 등록해주세요",
                    style = ModooTheme.typography.subtitle2_14_med,
                    color = Color.Red
                )
            }
        }
        ModooBottomNextRow(
            isButtonEnabled = screenState.registeredAreas.isNotEmpty(),
            onButtonClicked = {
                if (hasNotificationPermission(context = context)) {
                    onUpdateInterestArea()
                } else {
                    onShowPermissionDialog()
                }
            }
        )

    }
}

@Preview
@Composable
private fun PreviewOnboardingScreen(){
    OnboardingScreen(
        modifier = Modifier,
        screenState = OnboardingScreenState(),
        onTextChanged = {  },
        onFocusChanged = {  },
        onSuggestionClicked = {  },
        onRegisterClicked = {  },
        onAddressDismiss = {  },
        onUpdateInterestArea = { }
    )
}