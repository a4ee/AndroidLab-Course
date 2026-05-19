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
import com.example.myfirstproject.presentation.screens.onboarding.OnboardingScreen
import com.google.firebase.analytics.FirebaseAnalytics
import androidx.compose.ui.platform.LocalContext
import android.content.Context

@Composable
fun NavGraph() {
    val context = LocalContext.current
    val sharedPrefs = context.getSharedPreferences("app_prefs", Context.MODE_PRIVATE)
    val hasSeenOnboarding = sharedPrefs.getBoolean("has_seen_onboarding", false)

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

    NavHost(
        navController = navController,
        startDestination = if (hasSeenOnboarding) "search" else "onboarding"
    ) {
        composable("onboarding") {
            OnboardingScreen(
                onContinue = {
                    sharedPrefs.edit().putBoolean("has_seen_onboarding", true).apply()
                    navController.navigate("search") {
                        popUpTo("onboarding") { inclusive = true }
                    }
                }
            )
        }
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
