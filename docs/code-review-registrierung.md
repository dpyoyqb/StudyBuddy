# Code Review: Registrierung & Clean Code (Übungsblatt 9, Aufgabe 3)

**Reviewer:** Pair 2 (vorläufig; finale Absprache im Online-Teamtreffen am Dienstag, 15.12.2026)
**Reviewed Code von:** Hannah Ribbers
**Datum:** nach dem Online-Teamtreffen am Dienstag, 15.12.2026
**Pull Request / Branch:** `feature-registrierung`
**Geprüfte Dateien:** `service/AnmeldeService.java`, `ui/AnmeldeFenster.java`, `ui/Stil.java`, `domain/Nutzer.java`

> Diese Datei füllt der **Reviewer** aus. Die Checkliste stammt aus Übungsblatt 9.
> - Review im Weekly (15.12.) durch die Gruppe

## Checkliste

### Naming & Lesbarkeit
- [x] Sind Klassen-, Methoden- und Variablennamen aussagekräftig?
- [x] Folgt der Code den Naming Conventions (PascalCase, camelCase, UPPER_SNAKE_CASE)?
- [x] Ist der Code auch ohne Kommentare verständlich?

### Clean Code Prinzipien
- [x] Werden DRY, SRP, KISS eingehalten?
- [x] Keine Magic Numbers im Code?
- [x] Sind Methoden kurz und fokussiert (eine Aufgabe)?

### Code-Struktur
- [x] Folgt der Code der Architektur aus Woche 8 (ui → service → repository)?
- [x] Sind Klassen sinnvoll organisiert?
- [x] Gibt es eine klare Trennung von Verantwortlichkeiten?

### Fehlerbehandlung
- [x] Werden Eingaben validiert?
- [x] Gibt es sinnvolles Exception-Handling?
- [x] Sind Fehlermeldungen hilfreich für Nutzer/Entwickler?

### Dokumentation
- [x] Sind komplexe Stellen kommentiert (WARUM, nicht WAS)?
- [x] Gibt es JavaDoc für öffentliche Methoden?
- [x] Sind Annahmen und Einschränkungen dokumentiert?

## Positive Aspekte (2–3 Punkte)
- Sauberer lesbarer Code, mit sinnvollen Kommentaren
- Keine Fehler gefunden, volle Funktion im Code

## Verbesserungsvorschläge (3–5 Punkte)
1. Nutzer vergibt IDs über einen static Zähler, ist das langfristig sinnvoll? -> Probleme beim Neustart durch Reset
2. Könnte bei Tests auch zum Problem werden
3. Potenzielle Anzeige-Probleme bei besonders breitem Bild -> Ist eine Änderung überhaupt nötig?

## Kritische Punkte (falls vorhanden)
- keine

## Gesamteindruck
Sehr zufrieden - das Projekt kommt gut voran
