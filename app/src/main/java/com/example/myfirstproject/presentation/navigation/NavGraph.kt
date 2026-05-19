package com.example.myfirstproject.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.myfirstproject.presentation.screens.detail.DetailsScreen
import com.example.myfirstproject.presentation.screens.search.SearchScreen

@Composable
fun NavGraph() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "search") {
        composable("search") {
            SearchScreen(
                onGameClick = { gameId ->
                    navController.navigate("details/$gameId")
                }
            )
        }
        composable(
            route = "details/{gameId}",
            arguments = listOf(navArgument("gameId") { type = NavType.LongType })
        ) { backStackEntry ->
            val gameId = backStackEntry.arguments?.getLong("gameId") ?: return@composable
            DetailsScreen(
                gameId = gameId,
                onBack = { navController.popBackStack() }
            )
        }
    }
}
