package com.example.myfirstproject.data

import com.example.myfirstproject.entity.Notification
import com.example.myfirstproject.entity.NotificationPriority
import com.example.myfirstproject.notiffication.AppNotificationManager
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class NotificationRepository(
    private val notificationManager: AppNotificationManager
) {
    private val _notifications = MutableStateFlow<List<Notification>>(emptyList())
    private val notifications: Flow<List<Notification>> = _notifications.asStateFlow()

    private var notificationIdCounter = 0

    suspend fun createNotification(
        title: String,
        content: String,
        priority: NotificationPriority,
        isExpandable: Boolean = false,
        shouldOpenApp: Boolean = false,
        hasReplyAction: Boolean = false
    ): Int{
        val notificationId = generateNotificationId()

        val notification = Notification(
            id = notificationId,
            title = title,
            content = content,
            priority = priority,
            isExpandable = isExpandable,
            shouldOpenApp =  shouldOpenApp,
            hasReplyAction = hasReplyAction
        )

        notificationManager.showNotification(notification)

        _notifications.update { oldList ->
            oldList + notification
        }

        return notificationId
    }

    suspend fun updateNotification(id: Int, content: String): Boolean {
        var updated = false


        val existsInSystem = notificationManager.notificationExists(id)
        if (!existsInSystem){
            return false
        }
        val existingNotification = _notifications.value.find { it.id == id }

        if (existingNotification == null) {
            return false
        }


        _notifications.update { oldList ->
            oldList.map { notification ->
                if (notification.id == id) {
                    updated = true
                    val updatedNotification = notification.copy(content = content)

                    notificationManager.showNotification(updatedNotification)

                    updatedNotification
                } else {
                    notification
                }
            }
        }

        return updated
    }


    suspend fun cancelAllNotifications() {
        notificationManager.cancelAllNotifications()
        _notifications.update { emptyList() }
    }

    suspend fun notificationExists(id: Int): Boolean {
        return notificationManager.notificationExists(id)
    }

    fun getNotificationById(id: Int): Notification? {
        return _notifications.value.find { it.id == id }
    }



    private fun generateNotificationId(): Int {
        return notificationIdCounter++
    }
}