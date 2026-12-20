# StudyBuddy

[![CI/CD Pipeline](https://github.com/dpyoyqb/StudyBuddy/actions/workflows/ci.yml/badge.svg)](https://github.com/dpyoyqb/StudyBuddy/actions/workflows/ci.yml)

Software für Studierende
von Studierenden

<img width="500" alt="Logo_schmal" src="https://github.com/user-attachments/assets/81709b9a-c4d8-4042-b29a-eeda30371968" />

Semesterprojekt im Modul **Softwaretechnik** (Prof. Dr. Selcan Ipek-Ugay), BHT – B.Sc. IT-Sicherheit Online, WiSe 2026/27.

## Projektidee

StudyBuddy ist eine Lern- und Austauschplattform von Studierenden für Studierende. Nutzer melden sich mit ihrer Hochschul-E-Mail-Adresse an und können Notizen, Altklausuren, Vorlesungsunterlagen und Transkripte hochladen und miteinander teilen. Fragen lassen sich direkt an einer bestimmten Stelle im Dokument hinterlegen und von anderen beantworten. Für Lerngruppen gibt es geschützte eigene Bereiche, denen man über einen Einladungslink beitritt. Ein Teddybär begleitet die Nutzer als Maskottchen und Avatar, der mit zunehmender Aktivität weitere Accessoires freischaltet.

## Kernfunktionen (Muss-Anforderungen)

| ID | Anforderung |
|---------|-------------|
| F01 | Anmeldung ausschließlich mit E-Mail-Adresse der Uni-Domain |
| F03–F05 | Hochladen und Teilen von Notizen, Altklausuren, Vorlesungsunterlagen und Transkripten |
| F08–F09 | Geschützte eigene Bereiche, Beitritt nur per Einladungslink, Inhalte nur für Mitglieder sichtbar |
| F11 | Standard-Avatar (Teddybär) für jeden Nutzer |
| NF01 | Passwörter werden ausschließlich gehasht gespeichert (bcrypt/Argon2) |
| NF02 | Gesamte Kommunikation verschlüsselt über HTTPS/TLS |
| NF03 | DSGVO-konforme Verarbeitung personenbezogener Daten |
| NF04 | Beim Hochladen bestätigt der Nutzer die Rechte am Inhalt |

Die vollständige Anforderungsliste (funktional und nicht-funktional, mit Prioritäten) liegt unter [anforderungen](./docs/anforderungen).

## Projektstruktur

```
StudyBuddy/
├── docs/               Projektdokumentation (Anforderungen, Diagramme, Architektur)
│    ├── anforderungen  Anforderungsliste als .xlsx
│    └── uml            Diagramme als .puml (PlantUML Text)
├── src/main/java/de/studybuddy/
│    ├── ui             Oberfläche (Swing-Fenster)
│    ├── service        Geschäftslogik (Anmeldung, Passwort-Hashing)
│    ├── repository     Datenzugriff (Nutzer speichern/finden)
│    ├── domain         Fachklassen aus dem Klassendiagramm
│    └── Main.java      Startpunkt
│    (src/main/resources: build-info.properties, wird beim Build befüllt)
├── tests/              Unit- und Integrationstests (JUnit 5)
├── .github/workflows/  CI/CD-Pipeline (GitHub Actions)
├── StudyBuddy_Bilder/  Logos, Avatar, Emojis und weitere Grafiken
├── pom.xml             Maven-Konfiguration (Build, Tests, Coverage, JAR)
├── LICENSE             Apache-2.0
├── README.md           Projektbeschreibung (diese Datei)
├── WORKFLOW.md         Team-Workflow, Branching-Strategie, Commit-Konventionen
└── .gitignore          Dateien, die nicht versioniert werden
```
## Aktueller Stand (Sprint 8–9)

**Architektur:** 3-Schichten-Architektur, Details im [Architektur-Dokument](./docs/architektur-dokument.md)

**Implementiert:**
- ✅ Anmeldung nur mit Hochschul-E-Mail (F01), Passwörter gehasht mit PBKDF2 (NF01)
- ✅ Begrüßung durch den Teddybären (F02)
- ✅ Registrieren mit Hochschul-E-Mail (F01)
- ✅ Standard-Avatar Teddybär für jeden Nutzer (F11, per TDD)

## Tests

**Test-Framework:** JUnit 5  
**Code Coverage:** 97 % Line Coverage, 100 % Branch Coverage mit JaCoCo (Ziel: ≥ 50 %, ohne Swing-Oberfläche)

**Tests ausführen:**
- IntelliJ: Rechtsklick auf `tests/` → *Run 'All Tests'*
- Maven: `mvn test` → Coverage-Report unter `target/site/jacoco/index.html`

**Test-Statistiken:**
- Unit Tests: 38
- Integration Tests: 6
- Gesamt: 44
- Status: ✅ Alle bestanden

Details: [Testing-Strategie](./docs/testing-strategie.md) · [TDD-Erfahrung](./docs/tdd-erfahrung.md) · [Testing-Ergebnis](./docs/testing-ergebnis.md)

## Build & CI/CD

**Build-Tool:** Maven ([Wahl](./docs/build-system-wahl.md) · [Befehle](./docs/build-befehle.md))  
**Pipeline:** GitHub Actions, läuft bei jedem Push und Pull Request ([Beschreibung](./docs/cicd-pipeline.md) · [Pipeline-Läufe](https://github.com/dpyoyqb/StudyBuddy/actions))

**Status:**
- Build: ✅ Passing
- Tests: ✅ 44/44 bestanden
- Coverage: 97 % (Quality Gate: ≥ 50 %)

Alles bauen und prüfen: `mvn clean verify` → JAR unter `target/studybuddy-0.1.0.jar`

## Starten

1. Projekt in IntelliJ öffnen, `pom.xml` als Maven-Projekt laden
2. `src/main/java/de/studybuddy/Main.java` ausführen
   – oder die gebaute JAR im Projektordner starten: `java -jar target/studybuddy-0.1.0.jar`
3. Testkonto: `test@bht-berlin.de` / `StudyBuddy2026!`

## Team und Rollen

Jedes Teammitglied ergänzt seine Rolle über einen eigenen Feature-Branch (siehe [WORKFLOW.md](WORKFLOW.md)).

### Hannah Ribbers

- **Rolle:** Anforderungen und Sicherheit
- **Aufgaben:** Pflege der Anforderungsliste, Projektdokumentation

### Patrick Schneider

- **Rolle:** Quality Control und Corporate Design
- **Aufgaben:** Gestaltung & Grafik, Gesamtbild, Marketing

### Leon Rentsch

- **Rolle:** ...
- **Aufgaben:** ...

### Edgar Siegler

- **Rolle:** Konzeptentwicklung
- **Aufgaben:** Entwicklung von Ideen und Konzepten


## Mitarbeit

Wie wir mit Branches, Commits und Pull Requests arbeiten, steht in [WORKFLOW.md](WORKFLOW.md).
