package com.modoo.modoobox.feature.search.TeamInfo.composable

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.material3.TooltipState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.modoo.modoobox.core.designsystem.R
import com.modoo.modoobox.core.designsystem.component.ModooButton
import com.modoo.modoobox.core.designsystem.component.ModooDescriptionBox
import com.modoo.modoobox.core.designsystem.component.ModooTeamInfoTopbar
import com.modoo.modoobox.core.designsystem.theme.ModooTheme
import com.modoo.modoobox.feature.search.TeamInfo.ParticipationState
import com.modoo.modoobox.feature.search.TeamInfo.TeamInfoUiState
import com.modoo.modoobox.feature.search.TeamInfo.TeamInfoViewModel
import org.orbitmvi.orbit.compose.collectAsState
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.res.painterResource
import com.modoo.modoobox.core.designsystem.component.ParticipationStepRow
import com.modoo.modoobox.core.utils.feature.permission.CheckRequestPhotoPermission
import kotlinx.coroutines.delay

@Composable
fun TeamInfoContainer(
    modifier: Modifier = Modifier,
    viewModel: TeamInfoViewModel = hiltViewModel(),
    onNavigateToGallery: () -> Unit = {},
    onNavigateBack: () -> Unit = {}
) {
    val state = viewModel.collectAsState().value

    LaunchedEffect(Unit) {
        viewModel.loadTeamInfo()
    }

    if (state.requestPhotoPermission) {
        CheckRequestPhotoPermission(
            onPermissionGranted = {
                viewModel.onPermissionHandled()
                onNavigateToGallery()
            },
            onPermissionDenied = {
                viewModel.showPermissionDialog()
                viewModel.onPermissionHandled()
            }
        )
    }

    TeamInfoScreen(
        modifier = modifier,
        state = state,
        onJoinClicked = viewModel::onPermissionRequested,
        onShareClicked = viewModel::onShareClicked,
        onTooltipClosed = viewModel::onTooltipClosed,
        onBackClicked = onNavigateBack
    )
}

fun parseToSeconds(time: String): Int {
    val parts = time.split(":").map { it.toIntOrNull() ?: 0 }
    return when (parts.size) {
        3 -> parts[0] * 3600 + parts[1] * 60 + parts[2]
        2 -> parts[0] * 60 + parts[1]
        1 -> parts[0]
        else -> 0
    }
}

fun formatToHHMMSS(seconds: Int): String {
    val h = seconds / 3600
    val m = (seconds % 3600) / 60
    val s = seconds % 60
    return String.format("%02d:%02d:%02d", h, m, s)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TeamInfoScreen(
    state: TeamInfoUiState,
    modifier: Modifier = Modifier,
    onJoinClicked: () -> Unit, // 앨범 접근할때
    onShareClicked: () -> Unit,
    onTooltipClosed: () -> Unit,
    onBackClicked: () -> Unit = {}
) {
    val scrollState = rememberScrollState()
    val tooltipState = remember { TooltipState(initialIsVisible = state.showTooltip) }

    val backgroundColor = when (state.participationState) {
        ParticipationState.Failed -> Color(0xFFECECEC)
        ParticipationState.ThirdStageSuccess -> ModooTheme.color.LightYellow
        else -> Color.White
    }

    val stage = when (state.participationState) {
        ParticipationState.Joined -> 0
        ParticipationState.FirstStageSuccess -> 1
        ParticipationState.SecondStageSuccess -> 2
        ParticipationState.ThirdStageSuccess -> 3
        else -> -1
    }

    var remainingTimeString by remember { mutableStateOf("00:00:00") }

    LaunchedEffect(state.remainingTime) {
        var remainingSeconds = parseToSeconds(state.remainingTime)

        while (remainingSeconds > 0) {
            remainingTimeString = formatToHHMMSS(remainingSeconds)
            delay(1000)
            remainingSeconds--
        }

        remainingTimeString = "00:00:00"
    }

    LaunchedEffect(state.showTooltip) {
        if (state.showTooltip) tooltipState.show() else tooltipState.dismiss()
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(backgroundColor)
            .verticalScroll(scrollState)
    ) {
        ModooTeamInfoTopbar(
            teamAddress = state.address,
            remainingTime = remainingTimeString
        )

        when(state.participationState) {
            //노란색 배경처리
            ParticipationState.ThirdStageSuccess -> {

                //노란색 배경 영역
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(backgroundColor)
                        .padding(top = 16.dp, start = 10.dp, end = 10.dp)
                ){

                    //택배 건수 현황 부분
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 22.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ){
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center
                        ){
                            Text(
                                text = "${state.currentParcelCount}",
                                style = ModooTheme.typography.head1_32_sb,
                                color = ModooTheme.color.Blue6
                            )
                            Text(
                                text = " / ${state.maxParcelCount}건",
                                style = ModooTheme.typography.head6_20_sb,
                                color = ModooTheme.color.Gray6,
                            )
                        }
                        Text(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 2.dp),
                            text = "모인 택배 갯수",
                            style = ModooTheme.typography.body4_12_reg,
                            color = ModooTheme.color.Black,
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(15.dp))
                    }
                    ModooDescriptionBox(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 7.dp, start = 12.dp, end = 12.dp),
                        backGroundColor = ModooTheme.color.White,
                        borderColor = ModooTheme.color.White,
                        borderWidth = 1.dp,
                        shape = RoundedCornerShape(topStart = 8.dp, topEnd = 8.dp, bottomStart = 0.dp, bottomEnd = 0.dp),
                        contentPadding = PaddingValues(top = 16.dp, bottom = 16.dp, start = 18.dp, end = 18.dp),
                        content = {
                            Column(
                                modifier = Modifier.fillMaxWidth(),
                                verticalArrangement = Arrangement.spacedBy(6.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ){
                                Text(
                                    text = buildAnnotatedString {
                                        withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) {
                                            append(state.address)
                                        }
                                        append("(으)로의 예상 배송일은 ")
                                        withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) {
                                            append("${state.expectedDays}일")
                                        }
                                        append("이에요.")
                                    },
                                    style = ModooTheme.typography.body4_11_reg,
                                    color = ModooTheme.color.Black
                                )
                            }
                        }
                    )
                }

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(ModooTheme.color.White)
                        .padding(horizontal = 32.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ){

                    Image(
                        painter = painterResource(id = R.drawable.image_happy_truck),
                        modifier = Modifier
                            .size(width = 160.dp, height = 160.dp)
                            .padding(top = 12.dp, bottom = 10.dp),
                        contentDescription = "happy truck"
                    )

                    Text(
                        text = "팀배송 성공!",
                        style = ModooTheme.typography.head7_18_sb,
                        color = ModooTheme.color.Black
                    )
                    Text(
                        text = "\uD83C\uDF89 배송비 100% 페이백",
                        style = ModooTheme.typography.head7_18_sb,
                        color = ModooTheme.color.Blue6
                    )
                    
                    //성사 현황 체크박스
                    val stepList = listOf(
                        Triple(10, " 성사 시 배송비 페이백 20%", 1),
                        Triple(15, " 성사 시 배송비 페이백 30%", 2),
                        Triple(20, " 성사 시 배송비 페이백 40%", 3),
                    )

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 28.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        stepList.forEach { (peopleCount, desc, stepNumber) ->
                            ParticipationStepRow(
                                peopleCount = peopleCount,
                                description = desc,
                                isChecked = stage >= stepNumber
                            )
                        }

                        ModooButton(
                            modifier = Modifier.padding(vertical = 27.dp),
                            onClick = onBackClicked,
                            backGroundColor = ModooTheme.color.Blue3,
                            cornerRadius = 18.dp,
                            contentPadding = PaddingValues(horizontal = 49.dp, vertical = 12.dp),
                            enabled = true,
                            text = "홈으로 돌아가기",
                            textStyle = ModooTheme.typography.subtitle2_14_med,
                            textColor = ModooTheme.color.White
                        )
                    }
                }
            }

            //회색 배경처리
            ParticipationState.Failed -> {

                //회색 배경 영역
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(backgroundColor)
                        .padding(top = 16.dp, start = 10.dp, end = 10.dp)
                ){

                    //택배 건수 현황 부분
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 22.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ){
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center
                        ){
                            Text(
                                text = "${state.currentParcelCount}",
                                style = ModooTheme.typography.head1_32_sb,
                                color = ModooTheme.color.Blue6
                            )
                            Text(
                                text = " / ${state.maxParcelCount}건",
                                style = ModooTheme.typography.head6_20_sb,
                                color = ModooTheme.color.Gray6,
                            )
                        }
                        Text(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 2.dp),
                            text = "모인 택배 갯수",
                            style = ModooTheme.typography.body4_12_reg,
                            color = ModooTheme.color.Black,
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(15.dp))
                    }
                    ModooDescriptionBox(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 7.dp, start = 12.dp, end = 12.dp),
                        backGroundColor = ModooTheme.color.White,
                        borderColor = ModooTheme.color.White,
                        borderWidth = 1.dp,
                        shape = RoundedCornerShape(topStart = 8.dp, topEnd = 8.dp, bottomStart = 0.dp, bottomEnd = 0.dp),
                        contentPadding = PaddingValues(top = 16.dp, bottom = 16.dp, start = 18.dp, end = 18.dp),
                        content = {
                            Column(
                                modifier = Modifier.fillMaxWidth(),
                                verticalArrangement = Arrangement.spacedBy(6.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ){
                                Text(
                                    text = buildAnnotatedString {
                                        withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) {
                                            append(state.address)
                                        }
                                        append("(으)로의 평균 배송일은 ")
                                        withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) {
                                            append("${state.averageDays}일")
                                        }
                                        append("이에요.")
                                    },
                                    style = ModooTheme.typography.body4_11_reg,
                                    color = ModooTheme.color.Black
                                )
                            }
                        }
                    )
                }

                //흰색 영역
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(ModooTheme.color.White)
                        .padding(horizontal = 32.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ){

                    Image(
                        painter = painterResource(id = R.drawable.image_sad_truck),
                        modifier = Modifier
                            .size(width = 160.dp, height = 160.dp)
                            .padding(top = 12.dp, bottom = 25.dp),
                        contentDescription = "sad truck"
                    )

                    Text(
                        text = "앗, 제한 시간 내에 \n팀이 모이지 못했어요. \uD83D\uDE22",
                        style = ModooTheme.typography.head7_18_sb,
                        color = Color.Red,
                        textAlign = TextAlign.Center
                    )

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 70.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {

                        Text(
                            text = "해당 주문번호/송장번호는 재사용할 수 없어요.",
                            style = ModooTheme.typography.cap1_11_reg,
                            color = ModooTheme.color.Black
                        )
                        ModooDescriptionBox(
                            modifier = Modifier.fillMaxWidth().padding(vertical = 5.dp),
                            backGroundColor = Color.White,
                            borderColor = ModooTheme.color.Blue3,
                            borderWidth = 1.dp,
                            shape = RoundedCornerShape(topStart = 8.dp, topEnd = 8.dp, bottomStart = 8.dp, bottomEnd = 8.dp),
                            content = {
                                Column(
                                    modifier = Modifier.fillMaxWidth(),
                                    verticalArrangement = Arrangement.spacedBy(4.dp)
                                ){
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                                    ){
                                        Text(
                                            text = "송장번호",
                                            style = ModooTheme.typography.cap1_10_reg,
                                            color = ModooTheme.color.Black
                                        )
                                        Text(
                                            text = "|",
                                            style = ModooTheme.typography.cap1_10_reg,
                                            color = ModooTheme.color.Gray3
                                        )
                                        Text(
                                            text = state.orderNumber ?: "-",
                                            style = ModooTheme.typography.cap1_10_reg,
                                            color = ModooTheme.color.Black
                                        )
                                    }

                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                                    ){
                                        Text(
                                            text = "주문번호",
                                            style = ModooTheme.typography.cap1_10_reg,
                                            color = ModooTheme.color.Black
                                        )
                                        Text(
                                            text = "|",
                                            style = ModooTheme.typography.cap1_10_reg,
                                            color = ModooTheme.color.Gray3
                                        )
                                        Text(
                                            text = state.orderNumber ?: "-",
                                            style = ModooTheme.typography.cap1_10_reg,
                                            color = ModooTheme.color.Black
                                        )
                                    }
                                }
                            }
                        )

                        ModooButton(
                            modifier = Modifier.padding(vertical = 27.dp),
                            onClick = onBackClicked,
                            backGroundColor = ModooTheme.color.Blue3,
                            cornerRadius = 18.dp,
                            contentPadding = PaddingValues(horizontal = 49.dp, vertical = 12.dp),
                            enabled = true,
                            text = "홈으로 돌아가기",
                            textStyle = ModooTheme.typography.subtitle2_14_med,
                            textColor = ModooTheme.color.White
                        )
                    }
                }

            }

            //미참여, 단순참여, 1단계성공, 2단계 성공시
            else -> {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(10.dp)
                ){
                    //택배 건수 설명 부분 & 툴팁 말풍선 부분 (겹침 허용)
                    Box(
                        modifier = Modifier.fillMaxWidth()
                    ){
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 22.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ){
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.Center
                            ){
                                Text(
                                    text = "${state.currentParcelCount}",
                                    style = ModooTheme.typography.head1_32_sb,
                                    color = ModooTheme.color.Blue6
                                )
                                Text(
                                    text = " / ${state.maxParcelCount}건",
                                    style = ModooTheme.typography.head6_20_sb,
                                    color = ModooTheme.color.Gray6,
                                )
                            }
                            Text(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 2.dp),
                                text = "모인 택배 갯수",
                                style = ModooTheme.typography.body4_12_reg,
                                color = ModooTheme.color.Black,
                                textAlign = TextAlign.Center
                            )
                            Spacer(modifier = Modifier.height(15.dp))
                        }

                        //버튼 부분
                        // 버튼 위 툴팁 먼저
                        if (stage != -1 && state.showTooltip) {
                            Column(
                                modifier = Modifier
                                    .padding(start = 22.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .background(ModooTheme.color.Blue1, RoundedCornerShape(8.dp))
                                        .padding(12.dp)
                                ) {
                                    Box {
                                        Text(
                                            text = "해당 팀에 이미 참여하셨어도, 동일 주소로\n" +
                                                    "여러 건을 보내신다면 택배를 추가 등록할 수 있어요!\n" +
                                                    "단, 페이백은 팀 당 한 건으로 제한됩니다.",
                                            style = ModooTheme.typography.cap1_10_reg,
                                            color = Color.Black,
                                            modifier = Modifier.padding(end = 16.dp)
                                        )
                                        Image(
                                            imageVector = ImageVector.vectorResource(id = R.drawable.icon_tooltip_close),
                                            contentDescription = "close",
                                            modifier = Modifier
                                                .align(Alignment.TopEnd)
                                                .clickable { onTooltipClosed() }
                                        )
                                    }
                                }

                                Canvas(
                                    modifier = Modifier
                                        .padding(start = 16.dp)
                                        .size(width = 20.dp, height = 10.dp)
                                ) {
                                    val path = Path().apply {
                                        moveTo(0f, 0f)
                                        lineTo(size.width / 2f, size.height)
                                        lineTo(size.width, 0f)
                                        close()
                                    }
                                    drawPath(path, color = Color(0xFFE6F5FF))
                                }
                            }
                        }
                    }

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 22.dp),
                    ){

                        // 버튼 Row 아래
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                        ) {
                            ModooButton(
                                modifier = Modifier.weight(1f),
                                onClick = onJoinClicked,
                                backGroundColor = if (stage == -1) ModooTheme.color.Blue3 else ModooTheme.color.Blue4,
                                text = if (stage == -1) "참여하기" else "추가하기",
                                textStyle = ModooTheme.typography.subtitle2_14_med,
                                textColor = Color.White,
                                cornerRadius = 6.dp,
                                contentPadding = PaddingValues(horizontal = 20.dp, vertical = 8.dp)
                            )
                            Spacer(modifier = Modifier.width(7.dp))
                            ModooButton(
                                modifier = Modifier.weight(1f),
                                onClick = onShareClicked,
                                text = "친구 알려주기",
                                textStyle = ModooTheme.typography.subtitle2_14_med,
                                textColor = Color.White,
                                cornerRadius = 6.dp,
                                contentPadding = PaddingValues(horizontal = 20.dp, vertical = 8.dp)
                            )
                        }

                        ModooDescriptionBox(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 7.dp),
                            backGroundColor = ModooTheme.color.Blue1,
                            borderColor = ModooTheme.color.Blue1,
                            borderWidth = 1.dp,
                            shape = RoundedCornerShape(topStart = 8.dp, topEnd = 8.dp, bottomStart = 8.dp, bottomEnd = 8.dp),
                            contentPadding = PaddingValues(top = 13.dp, bottom = 13.dp, start = 18.dp, end = 18.dp),
                            content = {
                                Column(
                                    verticalArrangement = Arrangement.spacedBy(6.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ){
                                    Text(
                                        text = buildAnnotatedString {
                                            withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) {
                                                append(state.address)
                                            }
                                            append("(으)로의 평균 배송일은 ")
                                            withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) {
                                                append("${state.averageDays}일")
                                            }
                                            append("이에요.")
                                        },
                                        style = ModooTheme.typography.body4_11_reg,
                                        color = ModooTheme.color.Black
                                    )

                                    Text(
                                        text = buildAnnotatedString {
                                            append("팀배송 성공 시 예상 배송일은 ")
                                            withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) {
                                                append("${state.expectedDays}일")
                                            }
                                            append("이에요.")
                                        },
                                        style = ModooTheme.typography.body4_11_reg,
                                        color = ModooTheme.color.Black
                                    )
                                }
                            }
                        )

                        //성사 현황 체크박스
                        val stepList = state.successThresholds.take(3).mapIndexed { index, step ->
                            val paybackPercent = when (index) {
                                0 -> 20
                                1 -> 30
                                2 -> 50
                                else -> 0
                            }
                            Triple(step.threshold, " 성사 시 배송비 페이백 ${paybackPercent}%", index + 1)
                        }

                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 28.dp)
                        ) {
                            stepList.forEach { (peopleCount, desc, stepNumber) ->
                                ParticipationStepRow(
                                    peopleCount = peopleCount,
                                    description = desc,
                                    isChecked = stage >= stepNumber
                                )
                            }
                        }
                    }
                }

            }
        }
    }
}

@Preview(name = "🟦 미참여 상태")
@Composable
fun PreviewTeamInfo_NotJoined() {
    TeamInfoScreen(
        state = TeamInfoUiState(
            participationState = ParticipationState.NotJoined,
            address = "전라북도 해남군 화산면",
            remainingTime = "01:49:10",
            currentParcelCount = 8,
            maxParcelCount = 10,
            averageDays = 3.8f,
            expectedDays = 1.4f,
            showTooltip = false,
            hasJoined = false
        ),
        onJoinClicked = {},
        onShareClicked = {},
        onTooltipClosed = {}
    )
}

//@Preview(name = "🟡 1단계 성공")
//@Composable
//fun PreviewTeamInfo_FirstStage() {
//    TeamInfoScreen(
//        state = TeamInfoUiState(
//            participationState = ParticipationState.FirstStageSuccess,
//            address = "전라북도 해남군 화산면",
//            remainingTime = "01:49:10",
//            currentParcelCount = 10,
//            maxParcelCount = 10,
//            averageDays = 3.8f,
//            expectedDays = 1.4f,
//            showTooltip = true,
//            hasJoined = true
//        ),
//        onJoinClicked = {},
//        onShareClicked = {},
//        onTooltipClosed = {},
//        onBackClicked = {}
//    )
//}
//
//@Preview(name = "🟡 2단계 성공")
//@Composable
//fun PreviewTeamInfo_SecondStage() {
//    TeamInfoScreen(
//        state = TeamInfoUiState(
//            participationState = ParticipationState.SecondStageSuccess,
//            address = "전라북도 해남군 화산면",
//            remainingTime = "01:49:10",
//            currentParcelCount = 15,
//            maxParcelCount = 10,
//            averageDays = 3.8f,
//            expectedDays = 1.4f,
//            showTooltip = true,
//            hasJoined = true
//        ),
//        onJoinClicked = {},
//        onShareClicked = {},
//        onTooltipClosed = {}
//    )
//}

@Preview(name = "🟡 3단계 성공")
@Composable
fun PreviewTeamInfo_ThirdStage() {
    TeamInfoScreen(
        state = TeamInfoUiState(
            participationState = ParticipationState.ThirdStageSuccess,
            address = "전라북도 해남군 화산면",
            remainingTime = "01:49:10",
            currentParcelCount = 20,
            maxParcelCount = 10,
            averageDays = 3.8f,
            expectedDays = 1.4f,
            showTooltip = false,
            hasJoined = true
        ),
        onJoinClicked = {},
        onShareClicked = {},
        onTooltipClosed = {}
    )
}

//@Preview(name = "✅ 팀 배송 성공")
//@Composable
//fun PreviewTeamInfo_Success() {
//    TeamInfoScreen(
//        state = TeamInfoUiState(
//            participationState = ParticipationState.Success,
//            address = "전라북도 해남군 화산면",
//            currentParcelCount = 20,
//            maxParcelCount = 10
//        ),
//        onJoinClicked = {},
//        onShareClicked = {},
//        onTooltipClosed = {}
//    )
//}

@Preview(name = "❌ 팀 배송 실패")
@Composable
fun PreviewTeamInfo_Failed() {
    TeamInfoScreen(
        state = TeamInfoUiState(
            participationState = ParticipationState.Failed,
            address = "전라북도 해남군 화산면",
            currentParcelCount = 2,
            maxParcelCount = 10,
            orderNumber = "5031036032587",
            invoiceNumber = "CJ대한통운 15100106673596"
        ),
        onJoinClicked = {},
        onShareClicked = {},
        onTooltipClosed = {}
    )
}
