# Testing Setup (Übungsblatt 10, Aufgabe 1)

- **Framework:** JUnit 5 (`org.junit.jupiter:junit-jupiter:5.10.1`, eingetragen in der `pom.xml`)
- **Coverage-Tool:** JaCoCo 0.8.11 (Maven-Plugin)
- **Setup abgeschlossen:** 16.12.2026
- **Test-Verzeichnis:** `tests/de/studybuddy/` – gleiche Package-Namen wie in `src/main/java/de/studybuddy/`
  (in der `pom.xml` über `<testSourceDirectory>tests</testSourceDirectory>` eingestellt, weil das Übungsblatt `tests/` statt `src/test/java/` vorgibt)
- **Erster Test:** `tests/de/studybuddy/SetupTest.java` (`assertTrue(true)`) → grüner Balken

## Ausführung

| Weg | Befehl |
|---|---|
| IntelliJ | Rechtsklick auf `tests/` → *Run 'All Tests'* |
| Maven | `mvn test` |
| Maven mit Coverage | `mvn test` → Report unter `target/site/jacoco/index.html` |
