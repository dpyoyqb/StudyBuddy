# Testing-Ergebnis Woche 10 (Übungsblatt 10, Aufgabe 5d)

**Datum:** 16.12.2026

## Test-Statistiken
- **Anzahl Unit Tests:** 38 (inkl. `SetupTest`)
- **Anzahl Integration Tests:** 6
- **Gesamt Tests:** 44
- **Alle Tests bestanden:** ✅

## Code Coverage
- **Tool:** JaCoCo 0.8.11 (`mvn test`)
- **Line Coverage:** 97 % (71 von 73 Zeilen)
- **Instruction Coverage:** 97 % (296 von 303)
- **Branch Coverage:** 100 % (26 von 26)
- **Ziel erreicht (≥ 50 %):** ✅

**Bewusst ausgenommen:** Paket `ui` (`AnmeldeFenster`, `Stil`) & `Main` (Einstellung in der `pom.xml`).
Begründung: Das ist reine Swing-Fenster- & Startlogik ohne eigene Geschäftsregeln. 
            Alle Regeln, die die Oberfläche anzeigt, liegen im `AnmeldeService` & sind dort getestet. 
            Die Oberfläche wird von Hand getestet. 
            Ohne diese Ausnahme würde die große Fensterklasse die Prozentzahl stark nach unten ziehen, ohne dass sie etwas über die Qualität der Logik aussagt.

## Coverage pro Paket
| Paket | Klassen | Line Coverage | Branch Coverage | Status |
|---|---|---|---|---|
| `domain` | `Nutzer`, `Avatar` | 100 % (23/23) | 100 % | ✅ vollständig getestet |
| `service` | `AnmeldeService`, `Pbkdf2PasswortHasher` | 95 % (42/44) | 100 % | ✅ gut getestet |
| `repository` | `InMemoryNutzerRepository` | 100 % (6/6) | – (keine Verzweigungen) | ✅ vollständig getestet |

**Nicht abgedeckt (2 Zeilen):** Der `catch`-Zweig in `Pbkdf2PasswortHasher.pbkdf2()`. Er greift nur, wenn der Algorithmus `PBKDF2WithHmacSHA256` im JDK fehlt. Das kommt in jedem aktuellen JDK nicht vor & lässt sich im Test nicht sinnvoll erzeugen.

## TDD-Feature
- **Feature:** F11 – Standard-Avatar (Teddybär), Klasse `Avatar`
- **Mit TDD entwickelt:** ✅ (siehe `tdd-erfahrung.md`)

## Lessons Learned
1. Gute Tests prüfen gezielt Grenzwerte (7 vs. 8 Zeichen) und Angriffsfälle (`evilbht-berlin.de`) & NICHT NUR den Normalfall.
2. Unit Tests ersetzen Abhängigkeiten durch Fakes, Integration Tests prüfen die echten Klassen zusammen. Durch die Architektur aus Woche 8 (Interfaces) ist das Testen deutlich einfacher.
3. TDD: Vorteil: Anforderungen werden genau durchdacht & der Code bleibt klein        Nachteil: anfangs ungewohnt & für die Oberfläche kaum anwendbar
4. Gefunden: `null` als E-Mail führt zu einer `NullPointerException` im `AnmeldeService` (über die Oberfläche nicht auslösbar)
5. Künftig: bei jeder neuen Regel im Service direkt einen Test schreiben, Tests laufen ab Woche 11 automatisch (in der CI-Pipeline)

## Nächste Schritte
- [ ] Tests in CI/CD-Pipeline integrieren (Woche 11)
- [x] Coverage ≥ 70 % (bereits 97 %)
- [ ] `null`-Eingaben im `AnmeldeService` sauber abfangen
