# Testing-Strategie (Übungsblatt 10, Aufgabe 3c)

## Unit Tests (isoliert)

| Testklasse | Getestete Klasse | Tests | Schwerpunkt |
|---|---|---|---|
| `domain/NutzerTest` | `Nutzer` | 8 | Konstruktor, Getter, Startpunkte, `punkteHinzufuegen` (Grenzwert 1, Exceptions bei 0 und negativ), fortlaufende IDs |
| `domain/AvatarTest` | `Avatar`, `Nutzer.getAvatar()` | 4 | TDD-Feature F11 (siehe `tdd-erfahrung.md`) |
| `service/AnmeldeServiceTest` | `AnmeldeService` | 20 | E-Mail-Prüfung (F01) mit Grenzfällen, Registrierungsregeln, Anmelden |
| `service/Pbkdf2PasswortHasherTest` | `Pbkdf2PasswortHasher` | 5 | NF01: kein Klartext, Format `Salt:Hash`, zufälliges Salt, falsches Passwort |

**Was wird getestet:**
- Konstruktor und Getter
- Geschäftslogik: Punktevergabe, E-Mail-Regeln, Passwortregeln
- Grenzwerte: Passwort mit genau 8 Zeichen (erlaubt) & 7 Zeichen (abgelehnt), 1 Punkt
- Exceptions: leerer Name, `null`, zu kurzes Passwort, fremde Domain, doppelte E-Mail
- Sicherheitsrelevante Grenzfälle der E-Mail-Prüfung: `evilbht-berlin.de`, `bht-berlin.de.evil.com`, zwei `@`, fehlender lokaler Teil

**Wie isolieren wir?** Im `AnmeldeServiceTest` wird der echte PBKDF2-Hasher durch einen `FakeHasher` ersetzt. Das ist nur möglich, weil `AnmeldeService` vom Interface `PasswortHasher` abhängt. So prüft der Unit Test nur die Regeln des Service & nicht das Hashing.

## Integration Tests (Zusammenspiel)

**Testklasse:** `integration/AnmeldeIntegrationTest` (6 Tests)

**Getestete Interaktion:** `AnmeldeService` + `InMemoryNutzerRepository` + `Pbkdf2PasswortHasher` + `Nutzer`: gleiche Zusammenstellung wie in `Main.java`

**Was wird getestet:**
- Registrieren & anschließend Anmelden (Hinzufügen und Abrufen)
- echter Hash im Repository enthält keinen Klartext
- falsches Passwort & unbekannte E-Mail liefern dasselbe Ergebnis (Akzeptanzkriterium Sprint 1)
- Anmelden mit anderer Schreibweise der E-Mail
- doppelte Registrierung wird abgelehnt & überschreibt das bestehende Konto nicht
- mehrere Nutzer: verschiedene IDs, verschiedene Hashes trotz gleichem Passwort

**Nicht automatisiert getestet:** die Swing-Oberfläche (`ui/AnmeldeFenster`, `ui/Stil`) & `Main`. 
                                Sie werden von Hand getestet (Programm starten, anmelden, registrieren). 
                                Die Regeln, die die Oberfläche anzeigt, kommen alle aus dem `AnmeldeService` & sind dort getestet.

## Lessons Learned
Der Unit Test prüft eine Klasse allein & ersetzt ihre Abhängigkeiten (hier den Hasher) durch einen Fake. 
Der Integration Test prüft, ob die echten Klassen richtig zusammenarbeiten. 
Beim Schreiben der Tests ist aufgefallen, dass `anmelden(null, …)` & `istUniEmail(null)` mit einer `NullPointerException` abbrechen. Über die Oberfläche passiert das nicht, weil Textfelder nie `null` liefern -> für spätere Aufrufer wäre eine saubere Prüfung besser
