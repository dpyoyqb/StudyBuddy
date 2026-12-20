# Build-Befehle Übersicht (Übungsblatt 11, Aufgabe 2c)

## Setup
- Java 17 (JDK) & Maven, in IntelliJ beides schon enthalten
- Projekt in IntelliJ öffnen, `pom.xml` wird automatisch als Maven-Projekt geladen
- Befehle laufen über das Maven-Fenster (rechts -> StudyBuddy -> Lifecycle) oder im Terminal mit `mvn …`

## Standard-Workflows

### Clean Build
```bash
mvn clean
```
Löscht den Ordner `target/` mit allen erzeugten Dateien.
Ergebnis: BUILD SUCCESS, Ordner `target/` gelöscht

### Tests ausführen
```bash
mvn test
```
Führt alle JUnit-Tests aus `tests/` aus & erzeugt den Coverage-Report unter `target/site/jacoco/index.html`.
Ergebnis: 44 Tests, 44 bestanden, 0 Fehler, 0 übersprungen
- AnmeldeServiceTest: 20, NutzerTest: 8, AnmeldeIntegrationTest: 6, Pbkdf2PasswortHasherTest: 5, AvatarTest: 4, SetupTest: 1
- Line Coverage: 97 % (ohne Swing-Oberfläche & Main)

### Anwendung bauen
```bash
mvn verify
```
Kompiliert, testet, baut die JAR & prüft das Quality Gate (Coverage ≥ 50 %).
Ergebnis: BUILD SUCCESS
- JAR: `target/studybuddy-0.1.0.jar`
- Versionierung: Git-Commit wird ausgelesen („Storing buildNumber: 163473d“)
- Quality Gate: „All coverage checks have been met.“

### Anwendung ausführen
```bash
java -jar target/studybuddy-0.1.0.jar
```
Im Projektordner starten, sonst findet die Anwendung die Bilder aus `StudyBuddy_Bilder/` nicht.
Ergebnis: Programm läuft, das Anmeldefenster mit dem Teddybären öffnet sich.

## Build-Zeiten
- Clean (`mvn clean`): ca. 3 Sekunden
- Clean Build mit Tests und JAR (`mvn clean verify`): ca. 25 Sekunden beim ersten Lauf (inkl. Download der Maven-Plugins)
- Nur Tests (`mvn test`): ca. 11 Sekunden