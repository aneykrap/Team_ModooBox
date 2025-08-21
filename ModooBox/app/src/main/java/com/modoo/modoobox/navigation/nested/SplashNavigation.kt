package com.modoo.modoobox.navigation.nested

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.modoo.modoobox.navigation.route.SplashRoute

internal fun NavGraphBuilder.splashNavigation(
    navController: NavHostController
){
    navigation<SplashRoute.Graph>(
        startDestination = SplashRoute.Splash
    ) {
        composable<SplashRoute.Splash> {
            //SplashScreenContainer()
        }
    }
}