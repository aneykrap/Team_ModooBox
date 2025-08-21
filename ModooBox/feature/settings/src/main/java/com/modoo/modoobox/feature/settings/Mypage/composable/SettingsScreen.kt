package com.modoo.modoobox.feature.settings.Mypage.composable

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.modoo.modoobox.core.designsystem.component.ModooPageTopbar
import com.modoo.modoobox.core.designsystem.component.ModooProfileEditBottomSheet
import com.modoo.modoobox.core.designsystem.component.ModooTwoButtonDialog
import com.modoo.modoobox.core.designsystem.component.MyPageProfileBox
import com.modoo.modoobox.core.designsystem.component.SettingPageItem
import com.modoo.modoobox.core.designsystem.theme.ModooTheme
import com.modoo.modoobox.core.utils.feature.permission.CheckRequestPhotoPermission
import com.modoo.modoobox.feature.settings.Mypage.SettingsUiState
import com.modoo.modoobox.feature.settings.Mypage.SettingsViewModel
import org.orbitmvi.orbit.compose.collectAsState

@Composable
fun SettingsContainer(
    modifier: Modifier = Modifier,
    selectedPhotoId : String = "",
    onNavigateToJoinedTeam: () -> Unit = {},
    onNavigateToPayback: () -> Unit = {},
    onNavigateToInterestArea: () -> Unit = {},
    onNavigateToAlert: () -> Unit = {},
    onNavigateToPolicy: () -> Unit = {},
    onNavigateToGallery: () -> Unit = {},
    viewModel: SettingsViewModel = hiltViewModel()
){
    val state by viewModel.collectAsState()
    val context = LocalContext.current

    var nickname by remember { mutableStateOf(state.userName) }
    var selectedPhotoUri by remember { mutableStateOf(state.photoUri) }

    LaunchedEffect(selectedPhotoId) {
        selectedPhotoUri.let {
            selectedPhotoUri = selectedPhotoId
        }
    }

    //프로필 편집 바텀시트
    if (state.showProfileEditDialog) {
        ModooProfileEditBottomSheet(
            nickname = nickname,
            onNicknameChange = { nickname = it },
            onProfileClicked = { viewModel.onPermissionRequested() },
            onSaveClicked = {
                viewModel.onSaveClicked(nickname, selectedPhotoUri, context)
                viewModel.hideProfileEditDialog()
            },
            onDismissRequest = { viewModel.hideProfileEditDialog() },
            photoUri = selectedPhotoId
        )
    }

    //사진 수정 버튼 누른 경우 -> 갤러리 권한 확인함
    if (state.requestPhotoPermission) {
        CheckRequestPhotoPermission(
            onPermissionGranted = { // 사진 권한 있으면 -> 갤러리 화면으로 이동
                viewModel.onPermissionHandled()
                onNavigateToGallery()
            },
            onPermissionDenied = { // 사진 권한 없으면 -> 권한 설정 다이얼로그 띄움
                viewModel.showPermissionDialog()
                viewModel.onPermissionHandled()
            }
        )
    }

    //권한 설정 다이얼로그
    if (state.showPermissionDialog) {
        ModooTwoButtonDialog(
            title = "권한 설정",
            content = "모두의택배 (이)가 내 갤러리에 \n" +
                    "접근하도록 허용할까요?",
            leftButtonContent = "거부하기",
            rightButtonContent = "허용하기",
            onDismissRequest = { viewModel.hidePermissionDialog() },
            onClickLeft = { viewModel.hidePermissionDialog() },
            onClickRight = { viewModel.onPermissionSettingClick(context.packageName) },
        )
    }

    SettingsScreen(
        state = state,
        modifier = modifier,
        onEditProfileClicked = viewModel::showProfileEditDialog,
        onJoinedTeamClicked = onNavigateToJoinedTeam,
        onPaybackClicked = onNavigateToPayback,
        onInterestAreaClicked = onNavigateToInterestArea,
        onAlertClicked = onNavigateToAlert,
        onPolicyClicked = onNavigateToPolicy
    )

}

@Composable
fun SettingsScreen(
    state: SettingsUiState,
    modifier: Modifier = Modifier,
    onEditProfileClicked: () -> Unit = {},
    onJoinedTeamClicked: () -> Unit = {},
    onPaybackClicked: () -> Unit = {},
    onInterestAreaClicked: () -> Unit = {},
    onAlertClicked: () -> Unit = {},
    onPolicyClicked: () -> Unit = {},
){

    val scrollState = rememberScrollState()

    Column(
        modifier = modifier
            .background(ModooTheme.color.Gray1)
            .verticalScroll(scrollState)
    ){
        ModooPageTopbar(
            modifier = Modifier,
            pageTitle = "마이페이지",
            showLeadingIcon = false
        )

        //프로필 사진 부분
        MyPageProfileBox(
            nickname = state.userName,
            totalPayback = state.payback.toString(),
            teamSuccessCount = state.joinedTeam,
            photoUri = state.photoUri,
            onEditProfileClicked = onEditProfileClicked
        )
        Spacer(Modifier.height(11.dp))

        SettingPageItem(
            modifier =  Modifier,
            pageName = "참여한 팀 목록",
            additionalText = "${state.joinedTeam} 팀",
            onClickContinue = onJoinedTeamClicked
        )
        SettingPageItem(
            modifier =  Modifier,
            pageName = "택배비 페이백",
            additionalText = "${state.payback.toString()} 원",
            onClickContinue = onPaybackClicked
        )
        Spacer(Modifier.height(11.dp))

        SettingPageItem(
            modifier =  Modifier,
            pageName = "관심 지역 설정",
            onClickContinue = onInterestAreaClicked
        )
        SettingPageItem(
            modifier =  Modifier,
            pageName = "알림",
            onClickContinue = onAlertClicked
        )
        Spacer(Modifier.height(11.dp))

        SettingPageItem(
            modifier =  Modifier,
            pageName = "약관 및 정책",
            onClickContinue = onPolicyClicked
        )
        
        Row(
            modifier = Modifier.padding(vertical = 16.dp, horizontal = 27.dp)
        ){
            Text(
                text = "로그아웃",
                style = ModooTheme.typography.body4_12_reg,
                color = ModooTheme.color.Gray4
            )
            Spacer(modifier = Modifier.width(14.dp))
            Text(
                text = "회원 탈퇴",
                style = ModooTheme.typography.body4_12_reg,
                color = ModooTheme.color.Gray4
            )

        }

    }
}

@Preview
@Composable
fun PreviewSettingsScreen(){
    val dummyState = SettingsUiState(
        userName = "활발한 새우",
        joinedTeam = 15,
        payback = 44000
    )
    SettingsScreen(
        state = dummyState
    )
}