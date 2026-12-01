package com.scamalert.app

import 【entity-android¦canonical_name=Android】.service.notification.NotificationListenerService
import 【entity-android¦canonical_name=Android】.service.notification.StatusBarNotification
import 【entity-android¦canonical_name=Android】.content.Intent

class WhatsAppListener : NotificationListenerService() {
    override fun onNotificationPosted(sbn: StatusBarNotification) {
        // Solo 【entity-WhatsApp¦canonical_name=WhatsApp】 e Telegram
        if (sbn.packageName != "com.whatsapp" && sbn.packageName != "com.whatsapp.w4b" && sbn.packageName != "org.telegram.messenger") return

        val text = sbn.notification.extras.getCharSequence("android.text")?.toString() ?: return
        val title = sbn.notification.extras.getCharSequence("android.title")?.toString() ?: ""

        val fullText = "$title: $text"
        val result = ScamAnalyzer.analyze(fullText)

        if (result.score >= 50) {
            // Manda notifica di allarme
            val intent = Intent(this, MainActivity::class.java).apply {
                putExtra("alert_text", fullText)
                putExtra("alert_label", result.label)
                flags = Intent.FLAG_ACTIVITY_NEW_TASK
            }
            startActivity(intent)
        }
    }
}
