# Sprint 1 – Retrospektive (Übungsblatt 9, Aufgabe 4c)

## Was haben wir erreicht?
- **F01 Anmelden mit Hochschul-E-Mail:** Fertig – in 3 Schichten umgebaut, Clean Code, JavaDoc
- **F01 Registrieren mit Hochschul-E-Mail:** Fertig – eigene Seite im Fenster, Regeln für Name, Passwortlänge, Domain und doppelte E-Mail
- **Code Review:** offen – vorläufig Pair 2 zugeordnet, finale Absprache im Online-Teamtreffen am Dienstag, 15.12.2026

## Was lief gut?
- Die Architektur aus Woche 8 hat sich bewährt: Die Registrierung ließ sich ergänzen, ohne `NutzerRepository` oder `PasswortHasher` anzufassen.
- Die Regeln (Passwortlänge, Domain) stehen nur im `AnmeldeService`; die Oberfläche zeigt nur die Meldungen an. Dadurch gibt es keine doppelte Prüflogik.
- Durch die Auslagerung in `Stil` ist `AnmeldeFenster` trotz dritter Seite übersichtlicher geworden.

## Was lief weniger gut?
- Die Umsetzung lag in diesem Sprint überwiegend bei einer Person; echtes Pair Programming hat noch nicht stattgefunden. Die Aufteilung in Pairs ist vorläufig abgesprochen und wird im Online-Teamtreffen am Dienstag, 15.12.2026 final festgelegt.
- Git-Hürden (Merge im Editor vim, IntelliJ zeigte verschobene Dateien erst nach Cache-Neuaufbau) haben Zeit gekostet.

## Lessons Learned
1. **Clean Code:** Benannte Konstanten (`MIN_PASSWORT_LAENGE`, `FENSTER_BREITE`) machen sichtbar, *was* eine Zahl bedeutet – und man ändert sie an genau einer Stelle.
2. **SRP:** Validierung gehört in den Service, nicht in die Oberfläche. Nur der Vergleich „Passwort zweimal gleich“ bleibt in der UI, weil der Service nur ein Passwort kennt.
3. **Commits:** Kleine Commits mit Typ-Präfix (`feat:`, `refactor:`, `docs:`) machen die Historie lesbar.

## Für nächsten Sprint
- [ ] Aufgaben früher im Team verteilen, damit Pair Programming tatsächlich stattfindet
- [ ] Unit Tests für `AnmeldeService` und `Nutzer` schreiben (Blatt 10)
- [ ] Nächste Story: Standard-Avatar (F11)
