package com.scamalert.app

object ScamAnalyzer {

    fun analyze(text: String): Result {
        val lower = text.lowercase()
        var score = 0
        val reasons = mutableListOf<String>()

        // Parole TRUFFA pesanti - 50 punti
        val heavyWords = listOf(
            "truffa", "bonifico", "iban", "codice otp", "verifica conto",
            "conto bloccato", "conto sospeso", "sospeso", "bloccato",
            "hai vinto", "vincita", "premio", "eredità",
            "clicca qui", "clicca sul link", "aggiorna i dati",
            "conferma i dati", "dati bancari", "carta bloccata",
            "agenzia delle entrate", "inps", "【entity-poste italiane¦canonical_name=Poste Italiane】",
            "pacchetto in giacenza", "dogana", "multa",
            "criptovaluta", "investimento sicuro", "guadagno facile"
        )

        for (w in heavyWords) {
            if (lower.contains(w)) {
                score += 50
                reasons.add("Trovata parola sospetta: '$w'")
            }
        }

        // Link sospetti - 40 punti
        if (lower.contains("http") || lower.contains("www.") || lower.contains(".it") || lower.contains(".com")) {
            score += 40
            reasons.add("Contiene un link")
        }

        // Urgenza - 30 punti
        val urgency = listOf("urgente", "immediatamente", "subito", "entro 24 ore", "entro oggi", "ultimo avviso", "scade oggi")
        for (w in urgency) {
            if (lower.contains(w)) {
                score += 30
                reasons.add("Tonno di urgenza: '$w'")
            }
        }

        // Richiesta soldi - 40 punti
        if (lower.contains("bonifico") || lower.contains("ricarica") || lower.contains("postepay") || lower.contains("【entity-paypal¦canonical_name=PayPal】") || lower.contains("euro") || lower.contains("€")) {
            score += 40
            reasons.add("Richiesta di soldi / bonifico")
        }

        return when {
            score >= 50 -> Result("PERICOLO - TRUFFA!", "🔴", score, reasons)
            score >= 30 -> Result("SOSPETTO", "🟡", score, reasons)
            else -> Result("SICURO", "🟢", score, reasons)
        }
    }

    data class Result(val label: String, val emoji: String, val score: Int, val reasons: List<String>)
}
