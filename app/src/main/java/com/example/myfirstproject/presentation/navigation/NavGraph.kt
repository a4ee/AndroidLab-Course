package com.example.myfirstproject.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.navigation.NavController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.myfirstproject.presentation.screens.detail.DetailsScreen
import com.example.myfirstproject.presentation.screens.search.SearchScreen
import com.google.firebase.analytics.FirebaseAnalytics

@Composable
fun NavGraph() {
    val navController = rememberNavController()

    DisposableEffect(navController) {
        val listener = NavController.OnDestinationChangedListener { _, destination, _ ->
            val route = destination.route ?: "unknown"
            val analytics = FirebaseAnalytics.getInstance(navController.context)
            val bundle = android.os.Bundle().apply {
                putString(FirebaseAnalytics.Param.SCREEN_NAME, route)
                putString(FirebaseAnalytics.Param.SCREEN_CLASS, route)
            }
            analytics.logEvent(FirebaseAnalytics.Event.SCREEN_VIEW, bundle)
        }
        navController.addOnDestinationChangedListener(listener)
        onDispose {
            navController.removeOnDestinationChangedListener(listener)
        }
    }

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
