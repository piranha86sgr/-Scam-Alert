package com.scamalert.app
object ScamAnalyzer {
 data class Result(val score:Int, val label:String, val signals:List<String>)
 fun analyze(text:String): Result {
  val t=text.lowercase(); var score=0; val signals=mutableListOf<String>()
  fun add(p:String,s:Int){ if(t.contains(p)){score+=s; signals.add(p)} }
  add("urgente",25); add("verifica",20); add("account bloccato",30); add("premio",25); add("hai vinto",30); add("pacco",20); add("codice",20); add("clicca",20); add("link",10); add("banca",15); add("poste",15); add("corriere",15); add("crypto",25); add("bonifico",25)
  if(text.contains("http")){score+=20; signals.add("contiene un link")}
  score=score.coerceIn(0,100)
  val label=when{score>=70->"PERICOLOSO - Probabile truffa"; score>=35->"SOSPETTO - Fai attenzione"; else->"SICURO - Nessun segnale forte"}
  return Result(score,label,signals)
 }
}
