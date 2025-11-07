package com.example.myfirstproject
import android.os.Bundle

import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.compose.rememberNavController
import com.example.myfirstproject.data.MessageRepository
import com.example.myfirstproject.data.NotificationRepository
import com.example.myfirstproject.notiffication.AppNotificationManager
import com.example.myfirstproject.presentation.navigation.NavGraph


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val context = LocalContext.current
            val notificationManager = remember { AppNotificationManager(context) }
            val notificationRepository = remember { NotificationRepository(notificationManager) }
            val navController = rememberNavController()
            NavGraph(navController, notificationManager, notificationRepository)

        }
    }
}



