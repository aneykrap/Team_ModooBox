@file:Suppress("IMPLICIT_CAST_TO_ANY")

package com.modoo.modoobox.feature.gallery.photoEdit.composable

import android.content.Context
import android.net.Uri
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.modoo.modoobox.core.designsystem.R
import com.modoo.modoobox.core.designsystem.component.ModooPageTopbar
import com.modoo.modoobox.core.designsystem.theme.ModooTheme
import com.modoo.modoobox.feature.gallery.photoEdit.EditTool
import com.modoo.modoobox.feature.gallery.photoEdit.PhotoEditViewModel
import androidx.compose.material3.Icon
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.zIndex
import coil3.compose.rememberAsyncImagePainter
import com.modoo.modoobox.core.designsystem.component.ModooOneButtonCustomDialog
import com.modoo.modoobox.feature.gallery.photoEdit.PhotoEditState
import kotlinx.coroutines.Job
import org.orbitmvi.orbit.compose.collectAsState
import kotlin.reflect.KFunction3

@Composable
fun PhotoEditContainer(
    modifier: Modifier = Modifier,
    photoId: String,
    teamId: Int,
    viewModel: PhotoEditViewModel = hiltViewModel(),
    onCloseClicked: () -> Unit,
    onNavigateToPrevScreen: () -> Unit // 분석 성공 시 본래 화면으로 돌이키는 함수 <- 이거 사이드이펙트로 처리하기
) {

    val state = viewModel.collectAsState().value
    val context = LocalContext.current

    // 사진 분석 성공하면 띄우는 다이얼로그
    if (state.showSuccessDialog) {
        ModooOneButtonCustomDialog(
            title = "사진 분석 완료",
            content = {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(4.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ){
                    Row {
                        Text(text = "주문번호:  ", style = ModooTheme.typography.body4_12_bold, color = ModooTheme.color.Blue3)
                        state.uploadResult?.let { Text(text = it.orderNumber, style = ModooTheme.typography.body4_12_reg, color = ModooTheme.color.Black) }
                    }
                    Row {
                        Text(text = "배송받는 주소:  ", style = ModooTheme.typography.body4_12_bold, color = ModooTheme.color.Blue3)
                        state.uploadResult?.let { Text(text = it.shippingAddress, style = ModooTheme.typography.body4_12_reg, color = ModooTheme.color.Black) }
                    }

                }
            },
            buttonContent = "확인했어요",
            onDismissRequest = {
                viewModel.hideSuccessDialog()
                onNavigateToPrevScreen()
            },
            onClickConfirm = {
                viewModel.hideSuccessDialog()
                onNavigateToPrevScreen()
            },
        )
    }

    if (state.showErrorDialog) {

        val dialogTitle = when (state.errorCode) {
            "MISSING_ORDER_NUMBER", "MISSING_SHIPPED_DATE", "MISSING_ADDRESS" -> "사진 인식 오류"
            "ORDER_DATE_INVALID", "ORDER_DUPLICATE", "ADDRESS_MISMATCH" -> "택배 등록 오류"
            else -> "주문서 인식 중 오류가 발생했습니다"
        }

        ModooOneButtonCustomDialog(
            title = dialogTitle,
            content = {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(4.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Row {
                        Text(
                            text = state.errorMsg,
                            style = ModooTheme.typography.body4_12_reg,
                            color = ModooTheme.color.Black
                        )
                    }
                    Text(
                        text = "사진을 다시 확인해주세요.",
                        style = ModooTheme.typography.body4_12_reg,
                        color = ModooTheme.color.Black
                    )
                }
            },
            buttonContent = "확인했어요",
            onDismissRequest = {
                viewModel.hideErrorDialog()
            },
            onClickConfirm = {
                viewModel.hideErrorDialog()
            },
        )
    }

    PhotoEditScreen(
        modifier = modifier,
        screenState = state,
        photoId = photoId,
        teamId = teamId,
        context = context,
        onToolSelected = viewModel::selectTool,
        onCompleteSelected = viewModel::uploadPhoto,
        onBackClicked = onCloseClicked,
    )
}

@Composable
fun PhotoEditScreen(
    modifier: Modifier = Modifier,
    screenState: PhotoEditState,
    photoId: String,
    teamId: Int,
    context: Context,
    onToolSelected: (EditTool) -> Unit,
    onCompleteSelected: KFunction3<Uri, Int, Context, Job>,
    onBackClicked: () -> Unit
) {
    var paths by remember { mutableStateOf(listOf<PathData>()) }
    var currentPath by remember { mutableStateOf<PathData?>(null) }

    var cropStart by remember { mutableStateOf<Offset?>(null) }
    var cropEnd by remember { mutableStateOf<Offset?>(null) }

    Box(
        modifier = Modifier.fillMaxSize()
    ){
        Column(
            modifier = modifier.background(color = ModooTheme.color.Black)
        ) {
            // 상단 앱바
            ModooPageTopbar(
                modifier = Modifier,
                showLeadingIcon = true,
                showTrailingIcon = true,
                leadingIcon = {
                    Image(
                        imageVector = ImageVector.vectorResource(id = R.drawable.icon_left_arrow),
                        contentDescription = "back",
                    )
                },
                onLeadingIconClicked = { onBackClicked() },
                trailingIcon = {
                    TextButton(
                        onClick = {
                            //여기에서 사진 등록 API를 쏘고,
                            onCompleteSelected(Uri.parse(photoId), teamId, context)
                        }
                    ) {
                        Text(
                            text = "완료",
                            style = ModooTheme.typography.subtitle1_16_med,
                            color = ModooTheme.color.Black
                        )
                    }
                },
            )

            Box(
                modifier = Modifier
                    .weight(1f)
                    .pointerInput(screenState.selectedTool) {
                        when (screenState.selectedTool) {
                            EditTool.Draw -> {
                                detectDragGestures(
                                    onDragStart = {
                                        currentPath = PathData(points = listOf(it))
                                    },
                                    onDrag = { change, _ ->
                                        currentPath = currentPath?.copy(
                                            points = currentPath!!.points + change.position
                                        )
                                    },
                                    onDragEnd = {
                                        currentPath?.let {
                                            paths = paths + it
                                        }
                                        currentPath = null
                                    }
                                )
                            }

                            EditTool.Crop -> {
                                detectDragGestures(
                                    onDragStart = {
                                        cropStart = it
                                        cropEnd = it
                                    },
                                    onDrag = { change, _ ->
                                        cropEnd = change.position
                                    }
                                )
                            }

                            null -> {}
                        }
                    }
            ) {
                Image(
                    painter = rememberAsyncImagePainter(Uri.parse(photoId)),
                    modifier = Modifier.fillMaxSize(),
                    contentDescription = "선택한 프로필 사진",
                    contentScale = ContentScale.Crop
                )

                Canvas(modifier = Modifier.fillMaxSize()) {
                    val drawPath = { pathData: PathData ->
                        for (i in 0 until pathData.points.size - 1) {
                            drawLine(
                                color = Color.Blue,
                                start = pathData.points[i],
                                end = pathData.points[i + 1],
                                strokeWidth = 12f,
                                cap = StrokeCap.Round
                            )
                        }
                    }
                    currentPath?.let { pathData ->
                        for (i in 0 until pathData.points.size - 1) {
                            drawLine(
                                color = Color.Red,
                                start = pathData.points[i],
                                end = pathData.points[i + 1],
                                strokeWidth = 12f,
                                cap = StrokeCap.Round
                            )
                        }
                    }

                    paths.forEach { drawPath(it) }
                    currentPath?.let { drawPath(it) }
                }
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(ModooTheme.color.Blue1)
                    .padding(vertical = 12.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                ToolButton(
                    icon = R.drawable.icon_crop,
                    label = "자르기",
                    selected = screenState.selectedTool == EditTool.Crop,
                    onClick = { onToolSelected(EditTool.Crop) }
                )

                ToolButton(
                    icon = R.drawable.icon_edit,
                    label = "색칠하기",
                    selected = screenState.selectedTool == EditTool.Draw,
                    onClick = { onToolSelected(EditTool.Draw) }
                )
            }
        }

        //로딩 시 덧씌우기
        if (screenState.isLoading) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.5f))
                    .zIndex(1f),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.loading_box_icon),
                        contentDescription = "로딩 중",
                        modifier = Modifier.size(60.dp)
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "분석이 진행되고 있어요...\n잠시만 기다려주세요.",
                        style = ModooTheme.typography.subtitle1_15_b,
                        textAlign = TextAlign.Center,
                        color = Color.White
                    )
                }
            }
        }
    }
}

@Composable
fun ToolButton(
    icon: Int,
    label: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.clickable { onClick() }
    ) {
        Icon(
            imageVector = ImageVector.vectorResource(icon),
            contentDescription = label,
            modifier = Modifier.size(20.dp)
        )
        Text(
            text = label,
            style = ModooTheme.typography.body4_12_reg
        )
    }
}

data class PathData(
    val points: List<Offset>
)