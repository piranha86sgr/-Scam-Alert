package com.scamalert.app
import android.content.*
import android.provider.Telephony
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import android.app.*
class SmsReceiver: BroadcastReceiver(){
 override fun onReceive(c:Context,i:Intent){
  val msgs=Telephony.Sms.Intents.getMessagesFromIntent(i)
  val body=msgs.joinToString(" "){it.messageBody}
  val res=ScamAnalyzer.analyze(body)
  if(res.score>=35){
   val ch="scam_alert"; val nm=c.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
   nm.createNotificationChannel(NotificationChannel(ch,"Scam Alert",NotificationManager.IMPORTANCE_HIGH))
   val open=PendingIntent.getActivity(c,0,Intent(c,MainActivity::class.java).putExtra("sms_text",body),PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE)
   val n=NotificationCompat.Builder(c,ch).setSmallIcon(android.R.drawable.ic_dialog_alert).setContentTitle("⚠️ Possibile truffa rilevata (${res.score}/100)").setContentText(res.label).setStyle(NotificationCompat.BigTextStyle().bigText(body)).setContentIntent(open).setAutoCancel(true).build()
   NotificationManagerCompat.from(c).notify(1,n)
  }
 }
}
