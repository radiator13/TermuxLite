package com.termux.app

import android.app.Service
import android.content.Intent
import android.os.IBinder
import com.termux.lite.TermuxLiteService

/**
 * Compatibility entry point for official termux-tools commands (`termux-wake-lock`,
 * `termux-wake-unlock`), which invoke `com.termux/com.termux.app.TermuxService`.
 */
class TermuxService : Service() {

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        val action = intent?.action
        if (action != null) {
            val target = Intent(this, TermuxLiteService::class.java).setAction(action)
            try {
                startService(target)
            } catch (_: IllegalStateException) {
                try {
                    startForegroundService(target)
                } catch (_: Exception) {
                }
            }
        }
        stopSelf(startId)
        return START_NOT_STICKY
    }

    override fun onBind(intent: Intent?): IBinder? = null
}
