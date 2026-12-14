# Code Review: Registrierung & Clean Code (Übungsblatt 9, Aufgabe 3)

**Reviewer:** Pair 2 (vorläufig; finale Absprache im Online-Teamtreffen am Dienstag, 15.12.2026)
**Reviewed Code von:** Hannah Ribbers
**Datum:** nach dem Online-Teamtreffen am Dienstag, 15.12.2026
**Pull Request / Branch:** `feature-registrierung`
**Geprüfte Dateien:** `service/AnmeldeService.java`, `ui/AnmeldeFenster.java`, `ui/Stil.java`, `domain/Nutzer.java`

> Diese Datei füllt der **Reviewer** aus. Die Checkliste stammt aus Übungsblatt 9.

## Checkliste

### Naming & Lesbarkeit
- [ ] Sind Klassen-, Methoden- und Variablennamen aussagekräftig?
- [ ] Folgt der Code den Naming Conventions (PascalCase, camelCase, UPPER_SNAKE_CASE)?
- [ ] Ist der Code auch ohne Kommentare verständlich?

### Clean Code Prinzipien
- [ ] Werden DRY, SRP, KISS eingehalten?
- [ ] Keine Magic Numbers im Code?
- [ ] Sind Methoden kurz und fokussiert (eine Aufgabe)?

### Code-Struktur
- [ ] Folgt der Code der Architektur aus Woche 8 (ui → service → repository)?
- [ ] Sind Klassen sinnvoll organisiert?
- [ ] Gibt es eine klare Trennung von Verantwortlichkeiten?

### Fehlerbehandlung
- [ ] Werden Eingaben validiert?
- [ ] Gibt es sinnvolles Exception-Handling?
- [ ] Sind Fehlermeldungen hilfreich für Nutzer/Entwickler?

### Dokumentation
- [ ] Sind komplexe Stellen kommentiert (WARUM, nicht WAS)?
- [ ] Gibt es JavaDoc für öffentliche Methoden?
- [ ] Sind Annahmen und Einschränkungen dokumentiert?

## Positive Aspekte (2–3 Punkte)
- *(vom Reviewer auszufüllen)*
- *(vom Reviewer auszufüllen)*

## Verbesserungsvorschläge (3–5 Punkte)
1. *(vom Reviewer auszufüllen)*
2. *(vom Reviewer auszufüllen)*
3. *(vom Reviewer auszufüllen)*

> **Hinweise für den Reviewer – Stellen, die man hinterfragen kann:**
> - `Nutzer` vergibt IDs über einen `static`-Zähler – ist das langfristig sinnvoll?
> - `Stil.felderAusrichten()` macht auch die Link-Knöpfe volle Breite – gewollt?
> - Tests mit PBKDF2 (210.000 Iterationen) sind langsam – Test-Hasher für Blatt 10?
> - `AnmeldeService.anmelden()` gibt `null` zurück – wäre `Optional<Nutzer>` klarer?

## Kritische Punkte (falls vorhanden)
- *(vom Reviewer auszufüllen, ggf. „keine“)*

## Gesamteindruck
*(vom Reviewer auszufüllen, 2–3 Sätze)*
