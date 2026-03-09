package com.ucb.app.navigation
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.ucb.app.ui.screen.ProfileEditScreen
import com.ucb.app.ui.screen.ProfileScreen
import kotlinx.serialization.Serializable

@Composable
fun AppNavHost() {
    val navController = rememberNavController()


    NavHost(navController = navController, startDestination = NavRoute.Profile) {
        composable<NavRoute.Profile> {
            ProfileScreen()
        }


        composable<NavRoute.ProfileEdit> {
            ProfileEditScreen()
        }
    }
}


@Serializable
sealed class NavRoute{
    @Serializable
    object Profile: NavRoute()

    @Serializable
    object ProfileEdit: NavRoute()
}