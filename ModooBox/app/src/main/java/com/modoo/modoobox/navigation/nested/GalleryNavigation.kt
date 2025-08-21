package com.modoo.modoobox.navigation.nested

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.compose.navigation
import androidx.navigation.toRoute
import com.modoo.modoobox.feature.gallery.GalleryRoute
import com.modoo.modoobox.feature.gallery.albumList.composable.AlbumListContainer
import com.modoo.modoobox.feature.gallery.galleryGrid.composable.GalleryGridContainer
import com.modoo.modoobox.feature.gallery.photoCrop.composable.PhotoCropContainer
import com.modoo.modoobox.feature.gallery.photoEdit.composable.PhotoEditContainer
import com.modoo.modoobox.feature.settings.SettingsRoute

internal fun NavGraphBuilder.galleryNavigation(
    navController: NavHostController
) {

    navigation<GalleryRoute.Graph>(
        startDestination = GalleryRoute.AlbumList.applyDefault()
    ) {
        composable<GalleryRoute.AlbumList> { backStackEntry ->
            val prevRoute = navController.previousBackStackEntry?.destination?.route
            val route = backStackEntry.toRoute<GalleryRoute.AlbumList>()

            AlbumListContainer(
                modifier = Modifier.fillMaxSize(),
                fromProfileEdit = prevRoute == SettingsRoute.Mypage::class.qualifiedName,
                onAlbumSelected = { albumId, albumName ->
                    navController.popBackStack()
                    navController.navigate(GalleryRoute.GalleryGrid(albumId, albumName, route.teamId))
                },
                onBackClicked = {
                    navController.popBackStack()
                }
            )
        }

        composable<GalleryRoute.GalleryGrid> { backStackEntry ->
            val route = backStackEntry.toRoute<GalleryRoute.GalleryGrid>()

            GalleryGridContainer(
                modifier = Modifier.fillMaxSize(),
                albumId = route.albumId,
                albumName = route.albumName,
                onBackClicked = {
                    navController.popBackStack()
                },
                onConfirmSelected = { photoId ->
                    val prevRoute = navController.previousBackStackEntry?.destination?.route

                    when (prevRoute) {
                        //갤러리에서 프사 수정하는 용이면 PhotoCrop으로 보냄
                        SettingsRoute.Mypage::class.qualifiedName -> {
                            navController.popBackStack()
                            navController.navigate(GalleryRoute.PhotoCrop(photoId))
                        }
                        //주문번호 캡처 선택하는 용이면 PhotoEdit으로 보냄
                        else -> {
                            navController.popBackStack()
                            navController.navigate(GalleryRoute.PhotoEdit(photoId, route.teamId))
                        }
                    }
                }
            )
        }

        //주문번호 캡쳐한 사진 선택한 화면
        composable<GalleryRoute.PhotoEdit> { backStackEntry ->
            val route = backStackEntry.toRoute<GalleryRoute.PhotoEdit>()

            PhotoEditContainer(
                modifier = Modifier.fillMaxSize(),
                photoId = route.photoId,
                teamId = route.teamId,
                onCloseClicked = {
                    navController.popBackStack()
                },
                onNavigateToPrevScreen = {
                    navController.popBackStack()
                }
            )
        }

        composable<GalleryRoute.PhotoCrop> { backStackEntry ->
            val route = backStackEntry.toRoute<GalleryRoute.PhotoCrop>()

            PhotoCropContainer(
                modifier = Modifier.fillMaxSize(),
                photoId = route.photoId,
                onChooseSelected = { photoId: String ->

                    navController.previousBackStackEntry
                        ?.savedStateHandle
                        ?.set("selectedPhotoId", photoId)

                    navController.popBackStack()
                },
                onBackClicked = {
                    navController.popBackStack()
                }
            )
        }
    }
}