package com.example.myfirstproject.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.myfirstproject.presentation.screens.addgame.AddGameScreen
import com.example.myfirstproject.presentation.screens.gamelist.GameListScreen
import com.example.myfirstproject.presentation.screens.login.LoginScreen
import com.example.myfirstproject.presentation.screens.profile.ProfileScreen
import com.example.myfirstproject.presentation.screens.recovery.AccountRecoveryScreen
import com.example.myfirstproject.presentation.screens.registration.RegistrationScreen

@Composable
fun NavGraph(
    navController: NavHostController,
    startDestination: String,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = modifier
    ) {
        composable(Screen.Login.route) {
            LoginScreen(
                onNavigateToRegistration = {
                    navController.navigate(Screen.Registration.route)
                },
                onLoginSuccess = {
                    navController.navigate(Screen.GameList.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                },
                onNavigateToRecovery = {
                    navController.navigate(Screen.AccountRecovery.route)
                }
            )
        }

        composable(Screen.Registration.route) {
            RegistrationScreen(
                onNavigateToLogin = {
                    navController.popBackStack()
                },
                onRegistrationSuccess = {
                    navController.navigate(Screen.GameList.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.GameList.route) {
            GameListScreen(
                onNavigateToAddGame = {
                    navController.navigate(Screen.AddGame.route)
                },
                onNavigateToProfile = {
                    navController.navigate(Screen.Profile.route)
                }
            )
        }

        composable(Screen.AddGame.route) {
            AddGameScreen(
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }

        composable(Screen.Profile.route) {
            ProfileScreen(
                onNavigateBack = {
                    navController.popBackStack()
                },
                onLogout = {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(0) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.AccountRecovery.route) {
            AccountRecoveryScreen(
                onNavigateToLogin = {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(0) { inclusive = true }
                    }
                },
                onAccountRestored = {
                    navController.navigate(Screen.GameList.route) {
                        popUpTo(0) { inclusive = true }
                    }
                }
            )
        }
    }
}

