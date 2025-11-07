package com.example.myfirstproject.entity

data class Notification(
    val id: Int,
    val title: String = "",
    val content: String = "",
    val isExpandable: Boolean = false,
    val priority: NotificationPriority = NotificationPriority.MEDIUM,
    val shouldOpenApp: Boolean = false,
    val hasReplyAction: Boolean = false
)
