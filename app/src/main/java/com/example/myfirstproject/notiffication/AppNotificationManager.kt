package com.example.myfirstproject.notiffication

import android.app.NotificationChannel
import android.content.Context
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Intent
import android.os.Build
import android.util.Log
import androidx.compose.ui.res.stringResource
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.app.RemoteInput
import com.example.myfirstproject.MainActivity
import com.example.myfirstproject.R
import com.example.myfirstproject.data.MessageRepository
import com.example.myfirstproject.entity.Notification
import com.example.myfirstproject.entity.NotificationPriority


class AppNotificationManager(private val context: Context) {
    private val notificationManager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager


    companion object {
        const val KEY_TEXT_REPLY = "reply_text"
        const val KEY_NOTIFICATION_ID = "notification_id"
        const val REPLY_ACTION = "com.example.notificationsapp.REPLY_ACTION"
    }

    init {
        createNotificationChannels()
    }

    fun showNotification(notification: Notification) {
        val channelId = getChannelId(notification.priority)

        val builder = NotificationCompat.Builder(context, channelId)
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setContentTitle(notification.title)
            .setContentText(notification.content)
            .setPriority(mapPriorityToAndroid(notification.priority))
            .setAutoCancel(true)

        if (notification.isExpandable) {
            builder.setStyle(
                NotificationCompat.BigTextStyle()
                    .bigText(notification.content)
            )
        }

        if (notification.shouldOpenApp) {
            val intent = Intent(context, MainActivity::class.java).apply {
                flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                putExtra(context.getString(R.string.key_title), notification.title)

                putExtra(context.getString(R.string.key_content), notification.content)
            }
            val pendingIntent = PendingIntent.getActivity(
                context,
                notification.id,
                intent,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )
            builder.setContentIntent(pendingIntent)
        }

        if (notification.hasReplyAction) {
            val remoteInput = RemoteInput.Builder(KEY_TEXT_REPLY)
                .setLabel(context.getString(R.string.type_reply))
                .build()

            val replyIntent = Intent(context, ReplyReceiver::class.java).apply {
                action = REPLY_ACTION
                putExtra(KEY_NOTIFICATION_ID, notification.id)
            }

            val replyPendingIntent = PendingIntent.getBroadcast(
                context,
                notification.id,
                replyIntent,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_MUTABLE
            )

            val replyAction = NotificationCompat.Action.Builder(
                android.R.drawable.ic_menu_send,
                context.getString(R.string.reply),
                replyPendingIntent
            )
                .addRemoteInput(remoteInput)
                .build()

            builder.addAction(replyAction)
        }

        try {
            NotificationManagerCompat.from(context).notify(notification.id, builder.build())
        } catch (e: SecurityException) {
            e.message
        }
    }

    private fun createNotificationChannels() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channels = listOf(
                NotificationChannel(
                    context.getString(R.string.channel_min_id),
                    context.getString(R.string.channel_min_priority),
                    NotificationManager.IMPORTANCE_MIN
                ),
                NotificationChannel(
                    context.getString(R.string.channel_low_id),
                    context.getString(R.string.channel_low_priority),
                    NotificationManager.IMPORTANCE_LOW
                ),
                NotificationChannel(
                    context.getString(R.string.channel_default_id),
                    context.getString(R.string.channel_default_priority),
                    NotificationManager.IMPORTANCE_DEFAULT
                ),
                NotificationChannel(
                    context.getString(R.string.channel_high_id),
                    context.getString(R.string.channel_high_priority),
                    NotificationManager.IMPORTANCE_HIGH
                )
            )
            notificationManager.createNotificationChannels(channels)
        }
    }

    fun cancelNotification(id: Int) {
        notificationManager.cancel(id)
    }

    fun cancelAllNotifications() {
        notificationManager.cancelAll()
    }

    fun notificationExists(id: Int): Boolean {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            val activeNotifications = notificationManager.activeNotifications
            return activeNotifications.any { it.id == id }
        }
        return false
    }

    private fun getChannelId(priority: NotificationPriority): String {
        return when (priority) {
            NotificationPriority.MIN -> context.getString(R.string.channel_min_id)
            NotificationPriority.LOW -> context.getString(R.string.channel_low_id)
            NotificationPriority.MEDIUM -> context.getString(R.string.channel_default_id)
            NotificationPriority.HIGH -> context.getString(R.string.channel_high_id)
        }
    }


    private fun mapPriorityToAndroid(priority: NotificationPriority): Int {
        return when (priority) {
            NotificationPriority.MIN -> NotificationCompat.PRIORITY_MIN
            NotificationPriority.LOW -> NotificationCompat.PRIORITY_LOW
            NotificationPriority.MEDIUM -> NotificationCompat.PRIORITY_DEFAULT
            NotificationPriority.HIGH -> NotificationCompat.PRIORITY_HIGH
        }
    }


}