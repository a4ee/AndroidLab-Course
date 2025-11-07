package com.example.myfirstproject.notiffication

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import androidx.core.app.RemoteInput
import com.example.myfirstproject.data.MessageRepository
import com.example.myfirstproject.data.NotificationRepository
import com.example.myfirstproject.entity.Message
import kotlinx.coroutines.DelicateCoroutinesApi
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch

class ReplyReceiver(): BroadcastReceiver() {

    @OptIn(DelicateCoroutinesApi::class)
    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action == AppNotificationManager.REPLY_ACTION){
            val remoteInput = RemoteInput.getResultsFromIntent(intent)

            if (remoteInput != null){
                val replyText = remoteInput.getCharSequence(AppNotificationManager.KEY_TEXT_REPLY)?.toString()

                if (!replyText.isNullOrBlank()){

                    GlobalScope.launch {
                        val message = Message(
                            id = System.currentTimeMillis().toInt(),
                            content = "$replyText"
                        )
                        MessageRepository.addMessage(message)
                    }

                    val notificationId = intent.getIntExtra(AppNotificationManager.KEY_NOTIFICATION_ID, -1)

                    if (notificationId != -1){
                        val notificationManager = AppNotificationManager(context)
                        notificationManager.cancelNotification(notificationId)
                    }
                }
            }
        }
    }


}