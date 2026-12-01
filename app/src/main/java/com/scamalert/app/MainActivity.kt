package com.scamalert.app

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val inputText: EditText = findViewById(R.id.inputText)
        val resultText: TextView = findViewById(R.id.resultText)
        val checkButton: Button = findViewById(R.id.checkButton)

        val alertText = intent.getStringExtra("alert_text")
        val alertLabel = intent.getStringExtra("alert_label")
        if (alertText != null) {
            inputText.setText(alertText)
            resultText.text = "⚠️ $alertLabel\n\n$alertText"
        }

        checkButton.setOnClickListener {
            val text = inputText.text.toString()
            if (text.isBlank()) {
                resultText.text = "Scrivi o incolla un messaggio"
                return@setOnClickListener
            }
            val result = ScamAnalyzer.analyze(text)
            val reasonsText = if (result.reasons.isEmpty()) {
                "Nessun segnale sospetto trovato"
            } else {
                result.reasons.joinToString("\n- ", prefix = "\n\nMotivi:\n- ")
            }
            resultText.text = "${result.emoji} ${result.label} (Punteggio: ${result.score})$reasonsText"
        }
    }
}
