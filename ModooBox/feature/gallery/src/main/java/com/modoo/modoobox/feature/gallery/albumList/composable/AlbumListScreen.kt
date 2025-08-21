package com.modoo.modoobox.feature.gallery.albumList.composable

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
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
import com.modoo.modoobox.core.designsystem.component.ModooPageTopbar
import com.modoo.modoobox.core.designsystem.theme.ModooTheme
import com.modoo.modoobox.feature.gallery.albumList.AlbumListViewModel
import coil3.compose.rememberAsyncImagePainter
import com.modoo.modoobox.core.designsystem.component.ModooOneButtonDialog
import com.modoo.modoobox.feature.gallery.albumList.Album
import com.modoo.modoobox.feature.gallery.albumList.AlbumListState
import org.orbitmvi.orbit.compose.collectAsState

@Composable
fun AlbumListContainer(
    modifier : Modifier = Modifier,
    viewModel: AlbumListViewModel = hiltViewModel(),
    onAlbumSelected: (String, String) -> Unit = { _,_ -> },
    fromProfileEdit: Boolean = false,
    onBackClicked: () -> Unit = {},
){
    val state = viewModel.collectAsState().value

    LaunchedEffect(Unit) {
        viewModel.loadAlbums()
    }

    if (!fromProfileEdit && state.showCaution) {
        ModooOneButtonDialog(
            title = "주문 화면 업로드 시 주의하세요!",
            content = {
                Text(
                    text = buildAnnotatedString {
                        append("캡쳐된 사진에는 ")
                        withStyle(style = SpanStyle(color = Color(0xFF41B3F1), fontWeight = FontWeight.W600)) {
                            append("주문번호, 주문 일자, 배송받는 주소, 배송비")
                        }
                        append(" 정보가 꼭 한 화면에 보여야 합니다. 이에 해당하지 않은 사진을 업로드할 경우 팀 참여가 거절될 수 있습니다.")
                    },
                    style = ModooTheme.typography.body2_14_reg,
                    textAlign = TextAlign.Center,
                    color = ModooTheme.color.Black
                )
            },
            onDismissRequest = viewModel::hideCaution,
            onClickConfirm = viewModel::hideCaution,
            buttonContent = "확인했어요"
        )
    }

    AlbumListScreen(
        modifier = modifier,
        state = state,
        albumList = state.albumList,
        onAlbumSelected = onAlbumSelected,
        onBackClicked = onBackClicked,
    )
}

@Composable
fun AlbumListScreen(
    modifier: Modifier = Modifier,
    state: AlbumListState,
    albumList: List<Album>,
    onAlbumSelected: (String, String) -> Unit,
    onBackClicked: () -> Unit,
){
    Column(
        modifier = modifier
            .fillMaxSize()
    ){
        ModooPageTopbar(
            modifier = Modifier,
            pageTitle = "나의 앨범",
            backgroundColor = ModooTheme.color.Blue1,
            showLeadingIcon = true,
            leadingIcon = {
                Image(
                    imageVector = ImageVector.vectorResource(id = R.drawable.icon_left_arrow),
                    contentDescription = "back",
                )
            },
            onLeadingIconClicked = { onBackClicked() }
        )

        LazyColumn(modifier = Modifier.fillMaxSize()){
            items(albumList) { album ->
                AlbumItem(album = album, onAlbumSelected = onAlbumSelected)
            }
        }
    }
}

@Composable
fun AlbumItem(album: Album, onAlbumSelected: (String, String) -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onAlbumSelected(album.id, album.name) }
            .padding(vertical = 8.dp, horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Start
    ) {
        Image(
            painter = rememberAsyncImagePainter(album.coverUri),
            contentDescription = "앨범 대표 이미지",
            modifier = Modifier
                .size(64.dp)
                .aspectRatio(1f)
                .clip(RoundedCornerShape(6.dp))
        )
        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(start = 16.dp),
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = album.name,
                style = ModooTheme.typography.subtitle1_16_med,
                color = ModooTheme.color.Black
            )
            Text(
                text = album.count.toString(),
                style = ModooTheme.typography.body2_14_reg,
                color = ModooTheme.color.Black
            )
        }
    }
}

@Preview
@Composable
private fun PreviewAlbumListScreen(){
    AlbumListContainer()
}