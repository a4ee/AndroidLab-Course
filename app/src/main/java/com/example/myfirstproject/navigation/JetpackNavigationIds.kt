package com.example.myfirstproject.navigation

import androidx.navigation.compose.ComposeNavigator

enum class JetpackNavigationIds(val destination: String) {
    FirstScreen(destination = "first_screen"),
    SecondScreen(destination = "second_screen"),
    ThirdScreen(destination = "third_screen")
}