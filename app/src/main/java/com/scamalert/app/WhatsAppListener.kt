package com.scamalert.app

import android.content.Intent
import android.service.notification.NotificationListenerService
import android.service.notification.StatusBarNotification

class WhatsAppListener : NotificationListenerService() {

    override fun onNotificationPosted(sbn: StatusBarNotification) {
        val pkg = sbn.packageName
        if (pkg != "com.whatsapp" && pkg != "com.whatsapp.w4b" && pkg != "org.telegram.messenger") {
            return
        }

        val extras = sbn.notification.extras
        val text = extras.getCharSequence("android.text")?.toString() ?: return
        val title = extras.getCharSequence("android.title")?.toString() ?: ""

        val fullText = "$title: $text"
        val result = ScamAnalyzer.analyze(fullText)

        if (result.score >= 50) {
            val intent = Intent(this, MainActivity::class.java)
            intent.putExtra("alert_text", fullText)
            intent.putExtra("alert_label", result.label)
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
            startActivity(intent)
        }
    }
}
