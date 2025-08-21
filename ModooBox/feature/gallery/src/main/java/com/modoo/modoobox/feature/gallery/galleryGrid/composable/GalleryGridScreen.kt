package com.modoo.modoobox.feature.gallery.galleryGrid.composable

import android.net.Uri
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import coil3.compose.rememberAsyncImagePainter
import com.modoo.modoobox.core.designsystem.R
import com.modoo.modoobox.core.designsystem.component.ModooPageTopbar
import com.modoo.modoobox.core.designsystem.theme.ModooTheme
import com.modoo.modoobox.core.utils.feature.permission.CheckRequestPhotoPermission
import com.modoo.modoobox.feature.gallery.galleryGrid.GalleryGridState
import com.modoo.modoobox.feature.gallery.galleryGrid.GalleryGridViewModel
import org.orbitmvi.orbit.compose.collectAsState

@Composable
fun GalleryGridContainer(
    modifier: Modifier = Modifier,
    viewModel: GalleryGridViewModel = hiltViewModel(),
    albumId: String,
    albumName: String,
    onBackClicked: () -> Unit = {},
    onConfirmSelected: (String) -> Unit = {}
){
    val state = viewModel.collectAsState().value

    LaunchedEffect(albumId) {
        viewModel.loadPhotos(albumId)
    }

    GalleryGridScreen(
        modifier = modifier,
        state = state,
        albumName = albumName,
        onPhotoSelected = viewModel::onPhotoSelected,
        onConfirmSelected = onConfirmSelected,
        onBackClicked = onBackClicked,
    )
}

@Composable
fun GalleryGridScreen(
    modifier: Modifier = Modifier,
    state: GalleryGridState,
    albumName: String,
    onPhotoSelected: (Uri) -> Unit,
    onConfirmSelected: (String) -> Unit,
    onBackClicked: () -> Unit
) {
    Column(
        modifier = modifier
            .fillMaxSize()
    ) {

        ModooPageTopbar(
            modifier = Modifier,
            pageTitle = albumName,
            backgroundColor = ModooTheme.color.Blue1,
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
                    onClick = { state.selectedPhotoUri?.let { onConfirmSelected(it.toString()) } }
                ) {
                    Text(
                        text = "선택",
                        style = ModooTheme.typography.subtitle1_16_med,
                        color = if (state.selectedPhotoUri != null) ModooTheme.color.Black else ModooTheme.color.Gray5
                    )
                }
            },
        )

        LazyVerticalGrid(
            columns = GridCells.Fixed(4),
            modifier = Modifier.fillMaxSize(),
        ) {
            items(state.photoList) { photoUri ->
                PhotoItem(
                    uri = photoUri,
                    isSelected = photoUri == state.selectedPhotoUri,
                    onClick = { onPhotoSelected(photoUri) }
                )
            }
        }
    }
}

@Composable
fun PhotoItem(
    uri: Uri,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier.padding(2.dp).size(87.dp).clickable{ onClick() }
    ) {
        Image(
            painter = rememberAsyncImagePainter(uri),
            contentDescription = "사진",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        if (isSelected) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(color = ModooTheme.color.Dim_g_30)
            )
        }
    }
}