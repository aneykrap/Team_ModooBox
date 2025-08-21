package com.modoo.modoobox.navigation.nested

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.modoo.modoobox.feature.myteam.MyteamRoute
import com.modoo.modoobox.feature.myteam.composable.MyTeamContainer
import com.modoo.modoobox.feature.search.SearchRoute

internal fun NavGraphBuilder.myteamNavigation(
    navController: NavHostController
){

    navigation< MyteamRoute.Graph>(
        startDestination = MyteamRoute.MyteamList
    ){

        composable<MyteamRoute.MyteamList>{
            MyTeamContainer(
                onCreateTeamClicked = {
                    navController.popBackStack()
                    navController.navigate(SearchRoute.CreateTeam)
                },
                navigateToTeamInfo = { teamId ->
                    navController.navigate(SearchRoute.TeamInfo(teamId))
                }
            )
        }
    }
}