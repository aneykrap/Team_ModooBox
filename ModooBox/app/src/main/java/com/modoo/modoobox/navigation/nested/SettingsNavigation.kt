package com.modoo.modoobox.navigation.nested

import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.modoo.modoobox.feature.gallery.GalleryRoute
import com.modoo.modoobox.feature.search.SearchRoute
import com.modoo.modoobox.feature.settings.Alert.composable.AlertContainer
import com.modoo.modoobox.feature.settings.InterestArea.composable.InterestAreaContainer
import com.modoo.modoobox.feature.settings.SettingsRoute
import com.modoo.modoobox.feature.settings.Mypage.composable.SettingsContainer
import com.modoo.modoobox.feature.settings.Payback.composable.PaybackContainer
import com.modoo.modoobox.feature.settings.Policy.composable.PolicyContainer
import com.modoo.modoobox.feature.settings.TeamHistory.composable.TeamHistoryContainer

internal fun NavGraphBuilder.settingsNavigation(
    navController: NavHostController
) {

    navigation<SettingsRoute.Graph>(
        startDestination = SettingsRoute.Mypage
    ) {
        composable<SettingsRoute.Mypage> { backStackEntry ->
            val savedStateHandle = backStackEntry.savedStateHandle
            val selectedPhotoId = remember { mutableStateOf<String?>(null) }

            LaunchedEffect(Unit) {
                savedStateHandle.getLiveData<String>("selectedPhotoId").observeForever { result ->
                    selectedPhotoId.value = result
                }
            }

            SettingsContainer(
                selectedPhotoId = selectedPhotoId.value.toString(),
                onNavigateToJoinedTeam = {
                    navController.navigate(SettingsRoute.TeamHistory)
                },
                onNavigateToPayback = {
                    navController.navigate(SettingsRoute.Payback)
                },
                onNavigateToInterestArea = {
                    navController.navigate(SettingsRoute.InterestArea)
                },
                onNavigateToAlert = {
                    navController.navigate(SettingsRoute.Alert)
                },
                onNavigateToPolicy = {
                    navController.navigate(SettingsRoute.Policy)
                },
                onNavigateToGallery = {
                    navController.navigate(GalleryRoute.AlbumList.applyDefault())
                }
            )
        }

        composable<SettingsRoute.TeamHistory> {
            TeamHistoryContainer(
                onBackClicked = {
                    navController.popBackStack()
                },
                onTeamClicked = { teamId ->
                    navController.navigate(SearchRoute.TeamInfo(teamId))
                }
            )
        }

        composable<SettingsRoute.Payback> {
            PaybackContainer(
                onBackClicked = {
                    navController.popBackStack()
                },
            )
        }

        composable<SettingsRoute.InterestArea> {
            InterestAreaContainer(
                onBackClicked = {
                    navController.popBackStack()
                }
            )
        }

        composable<SettingsRoute.Alert> {
            AlertContainer(
                onBackClicked = {
                    navController.popBackStack()
                }
            )
        }

        composable<SettingsRoute.Policy> {
            PolicyContainer(
                onBackClicked = {
                    navController.popBackStack()

                }
            )
        }
    }
}