package com.example.alertnotificationsapp.viewmodel

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build
import androidx.core.app.NotificationCompat
import com.example.alertnotificationsapp.R
import com.example.alertnotificationsapp.model.FraudAlert
import dagger.hilt.android.qualifiers.ApplicationContext

object NotificationHelper {

    private const val CHANNEL_ID = "fraud_alert_channel"

    fun showFraudAlertNotification(context: Context, alert: FraudAlert){

        val notificationManager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        notificationManager.cancelAll()
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O){
            val channel = NotificationChannel(CHANNEL_ID, "Fraud_Alerts",
                NotificationManager.IMPORTANCE_HIGH).apply {
                    description = "Shows fraud alerts and suspicious activity"
                enableVibration(true)
                enableLights(true)
            }

            notificationManager.createNotificationChannel(channel)
        }

        val notification = NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(R.drawable.baseline_add_alert_24)
            .setContentTitle(alert.title)
            .setContentText(alert.message)
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setDefaults(NotificationCompat.DEFAULT_ALL)
            .setAutoCancel(true)
            .build()

        notificationManager.notify(alert.alertId.hashCode(),notification)
    }
}