package com.example.myfirstproject.presentation.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.myfirstproject.data.MessageRepository
import com.example.myfirstproject.data.NotificationRepository
import com.example.myfirstproject.notiffication.AppNotificationManager
import com.example.myfirstproject.presentation.screens.firstscreen.SettingsScreen
import com.example.myfirstproject.presentation.screens.secondscreen.EditNotificationScreen
import com.example.myfirstproject.presentation.screens.thirdscreen.MessageScreen

@Composable
fun NavGraph(
    navController: NavHostController,
    notificationManager: AppNotificationManager,
    notificationRepository: NotificationRepository,
){
    var selectedItem by rememberSaveable { mutableStateOf(0) }
    val screens = listOf(Screen.Settings, Screen.Edit, Screen.Messages)
    Scaffold(
        bottomBar = {
            NavigationBar {
                screens.forEachIndexed { index, screen ->
                    NavigationBarItem(
                        icon = { Icon(screen.icon, contentDescription = screen.title) },
                        label = { Text(screen.title) },
                        selected = selectedItem == index,
                        onClick = {
                            selectedItem = index
                            navController.navigate(screen.route) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Settings.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Screen.Settings.route) {
                SettingsScreen(notificationManager,notificationRepository)
            }
            composable(Screen.Edit.route) {
                EditNotificationScreen(notificationManager,notificationRepository)
            }
            composable(Screen.Messages.route) {
                MessageScreen()
            }
        }
    }
}