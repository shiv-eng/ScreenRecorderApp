package com.shivangi.screenrecorder.notification

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.content.getSystemService
import com.shivangi.screenrecorder.MainActivity
import com.shivangi.screenrecorder.R
import com.shivangi.screenrecorder.service.ScreenRecordService

object NotificationHelper {

    private const val CHANNEL_ID = "screen_recording_channel"
    private const val NOTIFICATION_ID = 1
    private const val STOP_ACTION = "com.shivangi.screenrecorder.STOP_RECORDING"

    fun createNotification(context: Context): Notification {
        val intent = Intent(context, MainActivity::class.java)
        val pendingIntent = PendingIntent.getActivity(
            context,
            0,
            intent,
            PendingIntent.FLAG_IMMUTABLE
        )

        // Stop Recording Intent
        val stopIntent = Intent(context, ScreenRecordService::class.java).apply {
            action = ScreenRecordService.STOP_RECORDING
        }
        val stopPendingIntent = PendingIntent.getService(
            context,
            1,
            stopIntent,
            PendingIntent.FLAG_IMMUTABLE
        )

        return NotificationCompat.Builder(context, CHANNEL_ID)
            .setContentTitle("Screen recording")
            .setContentText("Recording in progress...")
            .setSmallIcon(R.mipmap.ic_launcher)
            .setContentIntent(pendingIntent)
            .addAction(R.mipmap.ic_launcher, "Stop", stopPendingIntent) // Stop Button
            .setOngoing(true) // Prevents swipe dismissal
            .build()
    }

    fun createNotificationChannel(context: Context) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val serviceChannel = NotificationChannel(
                CHANNEL_ID,
                "Screen Recording Channel",
                NotificationManager.IMPORTANCE_DEFAULT
            )
            val notificationManager = context.getSystemService<NotificationManager>()
            notificationManager?.createNotificationChannel(serviceChannel)
        }
    }
}
