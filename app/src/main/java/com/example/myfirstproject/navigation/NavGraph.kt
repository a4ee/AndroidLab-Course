package com.example.myfirstproject.navigation

import android.annotation.SuppressLint
import androidx.compose.runtime.Composable
import androidx.navigation.NavGraph
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.myfirstproject.Keys
import com.example.myfirstproject.screen.firstscreen.FirstScreen
import com.example.myfirstproject.screen.secondscreen.SecondScreen
import com.example.myfirstproject.screen.thirdscreen.ThirdScreen
import com.example.myfirstproject.viewmodel.PostViewModel

@SuppressLint("ViewModelConstructorInComposable")
@Composable
fun NavGraph(
    navController: NavHostController
){

    val postViewModel = PostViewModel()
    NavHost(
        navController = navController,
        startDestination = JetpackNavigationIds.FirstScreen.destination){

        composable(route = JetpackNavigationIds.FirstScreen.destination){
            FirstScreen(navController)
        }

        composable(route = "${JetpackNavigationIds.SecondScreen.destination}?${Keys.PROFILE_EMAIL}={${Keys.PROFILE_EMAIL}}",
            arguments = listOf(navArgument(Keys.PROFILE_EMAIL) {
                type = NavType.StringType }
            )){ entry ->
            val userEmail = entry.arguments?.getString(Keys.PROFILE_EMAIL) ?: ""
            SecondScreen(
                userEmail,
                navController, postViewModel)
        }
        composable(route = JetpackNavigationIds.ThirdScreen.destination){
            ThirdScreen(navController, postViewModel = postViewModel)
        }

    }
}