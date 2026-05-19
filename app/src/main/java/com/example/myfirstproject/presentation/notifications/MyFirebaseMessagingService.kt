package com.example.myfirstproject.presentation.notifications

import android.Manifest
import android.annotation.SuppressLint
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.content.ContextCompat
import com.example.myfirstproject.R
import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage
import kotlin.random.Random

@SuppressLint("MissingPermission")
class MyFirebaseMessagingService : FirebaseMessagingService() {

    companion object {
        private const val PROMO_KIND = "promo"
        private const val AUTH_KIND = "auth"
    }

    override fun onNewToken(token: String) {
        super.onNewToken(token)
    }

    override fun onMessageReceived(message: RemoteMessage) {
        super.onMessageReceived(message)

        if (message.data.isNotEmpty()) {
            val kind = message.data["kind"]
            val title = message.data["title"] ?: "New Notification"
            val text = message.data["message"] ?: ""

            showNotification(kind, title, text)
        }
    }

    private fun showNotification(kind: String?, title: String, text: String) {
        val notificationManager = getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

        val channelId = when (kind) {
            PROMO_KIND -> "promo_channel_id"
            AUTH_KIND -> "auth_channel_id"
            else -> "default_channel_id"
        }
        val channelName = when (kind) {
            PROMO_KIND -> "Promotions"
            AUTH_KIND -> "Authentication"
            else -> "General Notifications"
        }

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                channelId,
                channelName,
                NotificationManager.IMPORTANCE_DEFAULT
            )
            notificationManager.createNotificationChannel(channel)
        }

        val builder = NotificationCompat.Builder(this, channelId)
            .setSmallIcon(R.drawable.ic_launcher_foreground)
            .setContentTitle(title)
            .setContentText(text)
            .setAutoCancel(true)
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)

        val notificationId = Random.nextInt()
        notificationManager.notify(notificationId, builder.build())
    }
}
