# Come avere l'APK SENZA installare Android Studio

## OPZIONE 1 - La più facile (30 secondi) - PWA
Usa la web app che hai già come app vera:
1. Apri Scam Alert su Chrome Android
2. Menu (3 puntini) > Aggiungi alla schermata Home / Installa app
3. Avrai l'icona Scam Alert come un'app vera
Pro: zero installazioni. Contro: non legge SMS in automatico, devi incollare.

## OPZIONE 2 - APK gratis con GitHub (5 minuti, senza installare nulla)
1. Vai su github.com e crea account gratis
2. Crea nuovo repository > Upload files > carica TUTTA questa cartella
3. Vai su Actions > Build APK > Run workflow
4. Aspetta 2-3 minuti > Scarica artifact "ScamAlert-APK"
5. Sul telefono apri il file .apk > Installa > Consenti installazione da origini sconosciute
Fatto! Hai l'app nativa con controllo SMS automatico.

## OPZIONE 3 - MIT App Inventor (senza codice)
Vai su ai2.appinventor.mit.edu, crea app con blocchi: Quando SMS arriva > Se contiene parole truffa > Mostra notifica.
