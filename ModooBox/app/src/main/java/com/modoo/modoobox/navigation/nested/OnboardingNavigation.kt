package com.modoo.modoobox.navigation.nested

import androidx.compose.ui.Modifier
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.compose.navigation
import com.modoo.modoobox.feature.onboarding.OnboardingRoute
import com.modoo.modoobox.feature.onboarding.composable.OnboardingContainer
import com.modoo.modoobox.feature.search.SearchRoute

internal fun NavGraphBuilder.onboardingNavigation(
    navController: NavHostController
) {

    navigation<OnboardingRoute.Graph>(
        startDestination = OnboardingRoute.Onboarding
    ) {
        composable<OnboardingRoute.Onboarding> {
             OnboardingContainer(
                 modifier = Modifier,
                 navigateToNextPage = {
                     navController.navigate(SearchRoute.Graph)
                 }
             )
        }
    }
}