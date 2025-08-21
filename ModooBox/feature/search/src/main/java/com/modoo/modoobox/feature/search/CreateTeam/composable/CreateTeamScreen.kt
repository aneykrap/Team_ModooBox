package com.modoo.modoobox.feature.search.CreateTeam.composable

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.hilt.navigation.compose.hiltViewModel
import com.modoo.domain.model.AreaInfo
import com.modoo.modoobox.core.designsystem.R
import com.modoo.modoobox.core.designsystem.component.ModooAddedAreaRow
import com.modoo.modoobox.core.designsystem.component.ModooBottomNextRow
import com.modoo.modoobox.core.designsystem.component.ModooButtonWithIcon
import com.modoo.modoobox.core.designsystem.component.ModooCreateTeamTopBar
import com.modoo.modoobox.core.designsystem.component.ModooDatePicker
import com.modoo.modoobox.core.designsystem.component.ModooDateTimeSelector
import com.modoo.modoobox.core.designsystem.component.ModooRadioButton
import com.modoo.modoobox.core.designsystem.component.ModooSearchBar
import com.modoo.modoobox.core.designsystem.component.ModooTimePicker
import com.modoo.modoobox.core.designsystem.component.ModooTwoButtonDialog
import com.modoo.modoobox.core.designsystem.theme.ModooTheme
import com.modoo.modoobox.core.utils.feature.calculateDays.getAvailableDates
import com.modoo.modoobox.core.utils.feature.permission.CheckRequestPhotoPermission
import com.modoo.modoobox.feature.search.CreateTeam.CreateTeamPageState
import com.modoo.modoobox.feature.search.CreateTeam.CreateTeamScreenSideEffect
import com.modoo.modoobox.feature.search.CreateTeam.CreateTeamScreenState
import com.modoo.modoobox.feature.search.CreateTeam.CreateTeamViewModel
import org.orbitmvi.orbit.compose.collectAsState

@Composable
fun CreateTeamContainer(
    modifier: Modifier = Modifier,
    viewModel: CreateTeamViewModel = hiltViewModel(),
    onNavigateToGallery: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    ){

    val state = viewModel.collectAsState().value
    val context = LocalContext.current

    //다이얼로그에 필요한 상태값인데,, 이걸 어떻게 저장하지? 심지어 월, 일은 제한도 있음.
    var hour by remember { mutableStateOf(9) }
    var minute by remember { mutableStateOf(58) }

    val availableDates = remember { getAvailableDates() }
    var selectedDate by remember { mutableStateOf(availableDates.first()) } // Pair(month, day)

    if (state.showDatePickerDialog) {
        Dialog(onDismissRequest = { viewModel.hideDatePickerDialog() }) {
            ModooDatePicker(
                modifier = Modifier
                    .padding(horizontal = 35.dp)
                    .fillMaxWidth(),
                selectedMonth = selectedDate.first,
                selectedDay = selectedDate.second,
                availableDates = availableDates,
                onDateChange = { month, day ->
                    selectedDate = month to day
                },
                onDismiss = { viewModel.hideDatePickerDialog() },
                onConfirm = {
                    viewModel.setDateDialog(selectedDate.first, selectedDate.second)
                    viewModel.hideDatePickerDialog()
                }
            )
        }
    }

    if (state.showTimePickerDialog) {
        Dialog(onDismissRequest = { viewModel.hideTimePickerDialog() }) {
            ModooTimePicker(
                modifier = Modifier.padding(horizontal = 45.dp).fillMaxWidth(),
                selectedHour = hour,
                selectedMinute = minute,
                onHourChange = { hour = it },
                onMinuteChange = { minute = it },
                onDismiss = { viewModel.hideTimePickerDialog() },
                onConfirm = {
                    viewModel.setTimeDialog(hour, minute)
                    viewModel.hideTimePickerDialog()
                }
            )
        }
    }

    if (state.requestPhotoPermission) {
        CheckRequestPhotoPermission(
            onPermissionGranted = {
                viewModel.onPermissionHandled()
                onNavigateToGallery(state.createdTeamId)
            },
            onPermissionDenied = {
                viewModel.showPermissionDialog()
                viewModel.onPermissionHandled()
            }
        )
    }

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


    CreateTeamScreen(
        modifier = modifier,
        screenState = state,

        //1번 함수
        onTextChanged = viewModel::updateText,
        onFocusChanged = viewModel::updateFocus,
        onSuggestionClicked = viewModel::selectSuggestion,
        onAreaDismiss = viewModel::removeAddress,

        //2번 함수
        onSelectRadioButton = viewModel::selectRadioButton,
        showDatePickerDialog = viewModel::showDatePickerDialog,
        showTimePickerDialog = viewModel::showTimePickerDialog,

        //3번 함수
        onPermissionRequested = viewModel::onPermissionRequested,

        onNextClicked = viewModel::navigateToNextPage,
    )

    LaunchedEffect(Unit) {
        viewModel.container.sideEffectFlow.collect { effect ->
            when (effect) {
                is CreateTeamScreenSideEffect.NavigateToTeamList -> {
                    onNavigateBack()
                }
                is CreateTeamScreenSideEffect.NavigateToSettings -> TODO()
                is CreateTeamScreenSideEffect.ShowToastMessage -> {
                    Toast.makeText(context, effect.message, Toast.LENGTH_LONG).show()
                }
            }
        }
    }

}

@Composable
fun CreateTeamScreen(
    modifier: Modifier = Modifier,
    screenState: CreateTeamScreenState,

    //1번 페이지 함수
    onTextChanged: (String) -> Unit,
    onFocusChanged: (Boolean) -> Unit,
    onSuggestionClicked: (AreaInfo) -> Unit,
    onAreaDismiss: (Int) -> Unit,

    //2번 페이지 함수
    onSelectRadioButton: (Int) -> Unit,
    showDatePickerDialog: () -> Unit,
    showTimePickerDialog: () -> Unit,

    //3번 페이지 함수
    onPermissionRequested: () -> Unit,

    onNextClicked: () -> Unit,
) {

    val scrollState = rememberScrollState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(color = ModooTheme.color.White)
    ) {
        ModooCreateTeamTopBar(
            totalPages = 3,
            currentPage = screenState.currentPage,
            title = "새로운 팀 만들기"
        )
        Column(
            modifier = Modifier
                .padding(vertical = 20.dp, horizontal = 20.dp)
                .weight(1f)
        ){
            Text(
                text = when (val currentState = screenState.currentState) {
                    is CreateTeamPageState.Page1State -> currentState.title
                    is CreateTeamPageState.Page2State -> currentState.title
                    is CreateTeamPageState.Page3State -> currentState.title
                },
                style = ModooTheme.typography.head7_18_sb,
                color = ModooTheme.color.Black,
                modifier = Modifier.padding(vertical = 15.dp)
            )

            //페이지마다 다르게 그려지는 부분
            Column(
                modifier = Modifier
                    .fillMaxSize()
            ){
                when (val currentState = screenState.currentState) {

                    //1페이지 -> SearchBar
                    is CreateTeamPageState.Page1State -> {

                        ModooSearchBar(
                            value = currentState.text,
                            status = currentState.searchBarStatus,
                            suggestions = currentState.allLocations,
                            onValueChange = onTextChanged,
                            onFocusChanged = onFocusChanged,
                            onSuggestionClick = onSuggestionClicked,
                        )

                        if (currentState.selectedArea == null) {
                            Column(
                                modifier = Modifier.fillMaxSize(),
                                verticalArrangement = Arrangement.Center,
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Text(
                                    text = "등록된 지역이 없습니다.",
                                    style = ModooTheme.typography.body1_15_reg,
                                    color = ModooTheme.color.Gray6,
                                    textAlign = TextAlign.Center,
                                )
                            }
                        } else {
                            Column(
                                modifier = Modifier.fillMaxWidth(),
                                verticalArrangement = Arrangement.Top,
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Spacer(modifier = Modifier.height(40.dp))
                                currentState.selectedArea?.let { areaInfo ->
                                    ModooAddedAreaRow(
                                        areaInfo = areaInfo,
                                        onDismiss = onAreaDismiss
                                    )
                                }
                            }
                        }

                    }

                    //2페이지 -> 라디오버튼 & 다이얼로그 트리거
                    is CreateTeamPageState.Page2State -> {

                        Column(
                            modifier = Modifier.fillMaxSize().padding(start = 16.dp),
                            horizontalAlignment = Alignment.Start
                        ){
                            Row(
                                modifier = Modifier.padding(vertical = 7.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ){
                                ModooRadioButton(
                                    modifier = Modifier.padding(end = 15.dp),
                                    selected = (currentState.selectedOption == 0),
                                    onClick = { onSelectRadioButton(0) }
                                )
                                Text(
                                    text = "지금 바로 개설하기",
                                    style = ModooTheme.typography.body4_12_reg,
                                    color = ModooTheme.color.Black
                                )
                            }

                            Row(
                                modifier = Modifier.padding(vertical = 7.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ){
                                ModooRadioButton(
                                    modifier = Modifier.padding(end = 15.dp),
                                    selected = (currentState.selectedOption == 1),
                                    onClick = { onSelectRadioButton(1) }
                                )
                                Text(
                                    text = "일주일 이내 개설 예약하기",
                                    style = ModooTheme.typography.body4_12_reg,
                                    color = ModooTheme.color.Black
                                )
                            }

                            //예약할 날짜, 시간 선택 컴포넌트
                            if (currentState.selectedOption == 1) {
                                ModooDateTimeSelector(
                                    modifier = Modifier.padding(horizontal = 15.dp, vertical = 10.dp),
                                    year = 2025,
                                    month = currentState.selectedMonth,
                                    day = currentState.selectedDay,
                                    hour = currentState.selectedHour,
                                    minute = currentState.selectedMinute,
                                    onYearClick = showDatePickerDialog,
                                    onMonthClick = showDatePickerDialog,
                                    onDayClick = showDatePickerDialog,
                                    onTimeClick = showTimePickerDialog
                                )
                            }
                        }
                    }

                    //3페이지 -> 버튼 2개 & 다이얼로그 트리거
                    is CreateTeamPageState.Page3State -> {

                        Column(
                            modifier = Modifier.fillMaxSize(),
                            horizontalAlignment = Alignment.Start
                        ){
                            Text(
                                text = "해당 주소로 배송될 택배 송장 사진을 업로드해주세요. 수신인 정보가 포함된 주문서 화면 캡쳐도 가능합니다.",
                                style = ModooTheme.typography.subtitle2_14_med,
                                color = ModooTheme.color.Black
                            )

                            Row(
                                modifier = Modifier.fillMaxWidth().padding(vertical = 20.dp),
                                horizontalArrangement = Arrangement.Center
                            ){

                                ModooButtonWithIcon(
                                    onClick = { onPermissionRequested() },
                                    cornerRadius = 6.dp,
                                    contentPadding = PaddingValues(horizontal = 11.dp, vertical = 10.dp),
                                    enabled = true,
                                    text = "갤러리에서 사진 선택하기 ",
                                    textStyle = ModooTheme.typography.title3_13_b,
                                    textColor = ModooTheme.color.White,
                                    leadingIcon = {
                                        Image(
                                            imageVector = ImageVector.vectorResource(id = R.drawable.icon_gallery),
                                            contentDescription = "gallery",
                                            modifier = Modifier.size(20.dp)
                                        )
                                    }
                                )
                            }
                        }

                    }
                }
            }
        }

        ModooBottomNextRow(
            isButtonEnabled = when (val currentState = screenState.currentState) {
                is CreateTeamPageState.Page1State -> currentState.selectedArea != null
                is CreateTeamPageState.Page2State -> {
                    if (currentState.selectedOption == 0) { true }
                    else if (currentState.selectedOption == 1){
                        (currentState.selectedHour != null && currentState.selectedMinute != null
                                && currentState.selectedMonth != null && currentState.selectedMinute != null)
                    } else false
                }
                is CreateTeamPageState.Page3State -> {
                    currentState.registerSuccess
                }
            },
            onButtonClicked = { onNextClicked() }
        )
    }
}

@Preview
@Composable
fun PreviewCreateTeamScreen(){

    CreateTeamScreen(
        modifier = Modifier,
        screenState = CreateTeamScreenState(),
        onTextChanged = {},
        onFocusChanged = {},
        onSuggestionClicked = {},
        onAreaDismiss = {},
        onSelectRadioButton = {},

        showDatePickerDialog = {},
        showTimePickerDialog = {},

        onPermissionRequested = {},

        onNextClicked = {}
    )
}