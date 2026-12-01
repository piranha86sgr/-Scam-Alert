package com.scamalert.app
import android.os.Bundle; import android.widget.*; import androidx.appcompat.app.AppCompatActivity
class MainActivity: AppCompatActivity(){
 override fun onCreate(s:Bundle?){
  super.onCreate(s); setContentView(R.layout.activity_main)
  val input=findViewById<EditText>(R.id.input); val btn=findViewById<Button>(R.id.btn); val out=findViewById<TextView>(R.id.output)
  intent.getStringExtra("sms_text")?.let{ input.setText(it); show(it,out) }
  btn.setOnClickListener{ show(input.text.toString(),out) }
 }
 fun show(t:String,out:TextView){ val r=ScamAnalyzer.analyze(t); out.text="Punteggio: ${r.score}/100\n${r.label}\n\nSegnali: ${r.signals.joinToString(", ")}\n\nSe sospetto: NON cliccare, NON rispondere, blocca il numero e segnala." }
}
