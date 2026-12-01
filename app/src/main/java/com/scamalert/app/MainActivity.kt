package com.scamalert.app

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Creiamo tutta la schermata da codice, niente XML, niente R.id
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(48, 48, 48, 48)
        }

        val titleView = TextView(this).apply {
            text = "ScamAlert - Controlla messaggio"
            textSize = 22f
        }

        val inputText = EditText(this).apply {
            hint = "Incolla qui il messaggio WhatsApp / SMS"
            minLines = 4
        }

        val checkButton = Button(this).apply {
            text = "CONTROLLA"
        }

        val resultText = TextView(this).apply {
            text = "Risultato qui..."
            textSize = 18f
        }

        layout.addView(titleView)
        layout.addView(inputText)
        layout.addView(checkButton)
        layout.addView(resultText)

        setContentView(layout)

        // Se arriva da WhatsApp, mostra subito l'allarme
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
