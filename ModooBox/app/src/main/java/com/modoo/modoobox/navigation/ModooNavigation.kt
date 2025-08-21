package com.modoo.modoobox.navigation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SearchBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.currentBackStackEntryAsState
import com.modoo.modoobox.core.designsystem.theme.ModooTheme
import com.modoo.modoobox.feature.myteam.MyteamRoute
import com.modoo.modoobox.feature.onboarding.OnboardingRoute
import com.modoo.modoobox.feature.search.SearchRoute
import com.modoo.modoobox.feature.settings.SettingsRoute
import com.modoo.modoobox.feature.signin.SignInRoute
import com.modoo.modoobox.navigation.modooNavbar.ModooNavType
import com.modoo.modoobox.navigation.modooNavbar.ModooNavigationBar
import com.modoo.modoobox.navigation.nested.galleryNavigation
import com.modoo.modoobox.navigation.nested.myteamNavigation
import com.modoo.modoobox.navigation.nested.onboardingNavigation
import com.modoo.modoobox.navigation.nested.searchNavigation
import com.modoo.modoobox.navigation.nested.settingsNavigation
import com.modoo.modoobox.navigation.nested.signInNavigation
import com.modoo.modoobox.navigation.nested.splashNavigation

@Composable
fun ModooNavigation(
    modifier: Modifier = Modifier,
    navController: NavHostController
) {

    val backStackEntry by navController.currentBackStackEntryAsState()
    var selectedNavBarItem by rememberSaveable { mutableStateOf(ModooNavType.SEARCH) }

    Scaffold(
        containerColor = Color.White,
        modifier = Modifier.navigationBarsPadding(),
        topBar = {
            Spacer(modifier = Modifier.padding(0.dp))
        },
        bottomBar = {
            if (backStackEntry?.destination?.shouldShowNavBar() == true){
                ModooNavigationBar(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(color = ModooTheme.color.Blue1),
                    selectedItem = selectedNavBarItem,
                    onItemClick = { item ->
                        if (selectedNavBarItem != item) {
                            selectedNavBarItem = item
                            navController.navigate(
                                when(item) {
                                    ModooNavType.SEARCH -> SearchRoute.TeamList
                                    ModooNavType.SETTINGS -> SettingsRoute.Mypage
                                    else -> MyteamRoute.MyteamList
                                }
                            ){
                                popUpTo(SearchRoute.TeamList) { inclusive = false }
                                launchSingleTop = true
                            }
                        }
                    }
                )
            }
        }
    ){ innerPadding ->
        NavHost(
            navController = navController,
            startDestination = SignInRoute.Graph,
            modifier = Modifier.padding(innerPadding)
        ) {

            splashNavigation(navController)
            signInNavigation(navController)
            onboardingNavigation(navController)
            searchNavigation(navController)
            myteamNavigation(navController)
            settingsNavigation(navController)
            galleryNavigation(navController)

        }
    }
}

private fun NavDestination.shouldShowNavBar(): Boolean {
    return when (route) {
        SearchRoute.TeamList::class.qualifiedName -> true
        MyteamRoute.MyteamList::class.qualifiedName -> true
        SettingsRoute.Mypage::class.qualifiedName -> true
        else -> false
    }

}