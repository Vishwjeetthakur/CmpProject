package com.vishwajeet.cmpproject.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.BlendMode.Companion.Screen
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.vishwajeet.cmpproject.ui.screens.GameDetailScreen
import com.vishwajeet.cmpproject.ui.screens.GameScreen
import com.vishwajeet.cmpproject.ui.screens.SplashScreen
import com.vishwajeet.cmpproject.viewmodel.GameViewModel

@Composable
fun AppNavigation(viewModel: GameViewModel) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.Splash
    ) {
        // 1. Splash Screen
        composable<Routes.Splash> {
            SplashScreen(onTimeout = {
                navController.navigate(Routes.Home) {
                    popUpTo(Routes.Splash) { inclusive = true }
                }
            })
        }

        // 2. Home Screen
        composable<Routes.Home> {
            GameScreen(
                viewModel = viewModel,
                onGameClick = { game ->
                    navController.navigate(
                        Routes.Detail(
                            title = game.title,
                            thumbnail = game.thumbnail,
                            genre = game.genre,
                            description = game.shortDescription
                        )
                    )
                }
            )
        }

        // 3. Detail Screen (Dummy)
        composable<Routes.Detail> { backStackEntry ->
            val args = backStackEntry.toRoute<Routes.Detail>()
            GameDetailScreen(args, onBack = { navController.popBackStack() })
        }
    }
}