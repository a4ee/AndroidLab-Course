package com.example.myfirstproject.presentation.navigation

sealed class Screen(val route: String) {
    object Login : Screen("login")
    object Registration : Screen("registration")
    object GameList : Screen("game_list")
    object AddGame : Screen("add_game")
    object Profile : Screen("profile")
    object AccountRecovery : Screen("account_recovery")
}

