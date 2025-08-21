package com.modoo.modoobox.navigation.nested

import android.util.Log
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.modoo.modoobox.feature.gallery.GalleryRoute
import com.modoo.modoobox.feature.search.CreateTeam.composable.CreateTeamContainer
import com.modoo.modoobox.feature.search.SearchRoute
import com.modoo.modoobox.feature.search.TeamInfo.composable.TeamInfoContainer
import com.modoo.modoobox.feature.search.TeamList.composable.TeamListContainer

internal fun NavGraphBuilder.searchNavigation(
    navController: NavHostController
){
    navigation<SearchRoute.Graph>(
        startDestination = SearchRoute.TeamList
    ){
        composable<SearchRoute.TeamList>{
            TeamListContainer(
                onCreateTeamClicked = {
                    navController.navigate(SearchRoute.CreateTeam)
                },
                navigateToTeamInfo = { teamId ->
                    navController.navigate(SearchRoute.TeamInfo(teamId)) }
            )
        }

        composable<SearchRoute.TeamInfo> {
            TeamInfoContainer(
                // 팀 세부 화면에서 주문 사진 등록할 때
                onNavigateToGallery = {
                    navController.navigate(GalleryRoute.AlbumList.applyDefault()) // 수정 필요 (지금 들어온 팀 아이디로)
                },
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }

        composable<SearchRoute.CreateTeam> {
            CreateTeamContainer(
                //팀 생성 과정 중 주문 사진 등록할 때
                onNavigateToGallery = { teamId ->
                    navController.navigate(GalleryRoute.AlbumList.applyTeamInfo(teamId))
                },
                onNavigateBack = {
                    navController.popBackStack()
                }

            )
        }
    }
}