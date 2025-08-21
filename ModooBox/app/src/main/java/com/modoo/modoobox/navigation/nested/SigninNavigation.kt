package com.modoo.modoobox.navigation.nested

import androidx.compose.ui.Modifier
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.modoo.modoobox.feature.onboarding.OnboardingRoute
import com.modoo.modoobox.feature.search.SearchRoute
import com.modoo.modoobox.feature.signin.SignInRoute
import com.modoo.modoobox.feature.signin.screen.SignInScreen

internal fun NavGraphBuilder.signInNavigation(
    navController: NavHostController
){
    navigation<SignInRoute.Graph>(
        startDestination = SignInRoute.SignIn,
    ){
        composable<SignInRoute.SignIn>{
            SignInScreen(
                modifier = Modifier,
                onNavigateToOnboarding = {
                    navController.navigate(OnboardingRoute.Graph)
                },
                onNavigateToSearch = {
                    navController.navigate(SearchRoute.Graph)
                }
            )
        }
    }
}