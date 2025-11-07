package com.example.myfirstproject.presentation.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Settings
import androidx.compose.ui.graphics.vector.ImageVector


sealed class Screen(
    val route: String,
    val title: String,
    val icon: ImageVector
) {
    object Settings: Screen(
        route = "settings",
        title = "Settings",
        icon = Icons.Default.Settings
    )

    object Edit: Screen(
        route = "edit",
        title = "Edit",
        icon = Icons.Default.Edit

    )

    object Messages: Screen(
        route = "message",
        title = "Message",
        icon = Icons.Default.Email


    )
}