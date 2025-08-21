package com.modoo.modoobox.notification

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.media.RingtoneManager
import android.os.Build
import android.util.Log
import androidx.core.app.NotificationCompat
import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage
import com.modoo.modoobox.MainActivity

class MyFirebaseMessagingService : FirebaseMessagingService() {

    override fun onNewToken(token: String) {
        super.onNewToken(token)
        Log.d("FCM", "New token: $token")
    }

    override fun onMessageReceived(remoteMessage: RemoteMessage) {
        NotificationHelper.createChannel(applicationContext)

        remoteMessage.notification?.let {
            val title = it.title ?: "알림"
            val message = it.body ?: "내용 없음"
            NotificationHelper.showSimpleNotification(applicationContext, title, message)
        }
    }
}
