# Architektur-Dokument StudyBuddy (Übungsblatt 8, Aufgabe 4)

*Stand: 14.12.2026 · Version 1.0*

## 1. Architekturstil
Wir nutzen eine **3-Schichten-Architektur** (ui → service → repository) plus ein `domain`-Package für die Fachklassen aus dem Klassendiagramm.

**Warum nicht MVC?** In Swing sind Ansicht und Steuerung (View und Controller) eng verbunden – die Klick-Behandlung steckt direkt im Fenster. Eine saubere MVC-Trennung wäre dort künstlich. Die 3 Schichten passen besser zu unserem nächsten Schritt: Die Speicherung (später SQLite) liegt klar abgegrenzt in einer eigenen Schicht.

**Warum nicht Hexagonal (Ports & Adapters)?** Für ein Semesterprojekt mit wenigen Klassen wäre das zu viel Aufwand. Einen Gedanken daraus nutzen wir trotzdem: Speicherung und Hashing sind über Interfaces angebunden und austauschbar.

## 2. Schichten und Komponenten
Diagramm: [architektur-diagramm.png](./architektur-diagramm.png)

| Schicht / Package | Aufgabe | Klassen (Stand Woche 8) |
|---|---|---|
| `de.studybuddy.ui` | Anzeige, Eingaben entgegennehmen | `AnmeldeFenster` |
| `de.studybuddy.service` | Regeln und Abläufe | `AnmeldeService`, `PasswortHasher`, `Pbkdf2PasswortHasher` |
| `de.studybuddy.repository` | Daten speichern und finden | `NutzerRepository`, `InMemoryNutzerRepository` |
| `de.studybuddy.domain` | Fachklassen aus dem Klassendiagramm | `Nutzer` |

**Abhängigkeitsregel:** Jede Schicht ruft nur die Schicht direkt darunter auf (ui → service → repository); alle Schichten dürfen die Fachklassen aus `domain` verwenden, `domain` selbst kennt keine andere Schicht.

## 3. SOLID-Prinzipien
Kurzfassung von [solid-analyse.md](./solid-analyse.md):
- **SRP:** Die alte `AnmeldeLogik` wurde in `AnmeldeService` (Regeln), `NutzerRepository` (Speichern) und `PasswortHasher` (Hashen) aufgeteilt.
- **DIP/OCP:** `AnmeldeService` hängt nur von Interfaces ab; neue Speicher- oder Hash-Verfahren kommen als neue Klassen dazu.
- **LSP/ISP:** Die Dokument-Vererbung und unsere kleinen Interfaces waren schon im Klassendiagramm sauber.

## 4. Design Patterns
- **Repository** (`NutzerRepository`) und **Strategy** (`PasswortHasher`), siehe [design-patterns-auswahl.md](./design-patterns-auswahl.md)

## 5. Technologie-Stack
Java 17, Swing, Maven, JUnit 5, PBKDF2 – Details in [technologie-stack.md](./technologie-stack.md)

## 6. Deployment-Überlegungen
- **aktuell:** Desktop-Anwendung, Start über IntelliJ (`Main.java`)
- **später:** als ausführbare `.jar`-Datei verteilen (`mvn package`), damit man StudyBuddy ohne IntelliJ starten kann
- **für das Teilen von Dokumenten zwischen Nutzern** reicht eine lokale Anwendung nicht – dafür braucht es einen zentralen Server mit Datenbank (dann gilt NF02: HTTPS/TLS)

## 7. Offene Punkte
- Lastenheft verlangt Browser/Smartphone, Swing ist nur Desktop → Entscheidung im Team nötig
- Nutzer gehen beim Beenden verloren → Persistenz (SQLite) in einem späteren Sprint
- Klassendiagramm v1.1: `NutzerRepository` und `AnmeldeService` ergänzen, `registrieren()/anmelden()` aus `Nutzer` entfernen, `Meldung` und `rolle` ergänzen (siehe Review Woche 5/6)
- Registrieren-Oberfläche fehlt noch (Story 2 im Sprint-Plan)
- Konto und Daten löschen (LF80, DSGVO) noch nicht umgesetzt
