# Build-System Wahl (Übungsblatt 11, Aufgabe 1)

**Gewähltes Build-System:** Maven

**Begründung:**
- StudyBuddy ist in Java 17 geschrieben, dafür sind Maven & Gradle die üblichen Build-Tools. Ant fällt weg, weil es keine eigene Verwaltung von Abhängigkeiten hat.
- Maven arbeitet nach „Convention over Configuration“: Die Standard-Abläufe (kompilieren, testen, paketieren) sind bereits festgelegt -> wir müssen nur wenige Einträge (in `pom.xml`) pflegen. Die XML-Syntax ist (für uns) leichter zu lesen als die Groovy/Kotlin-DSL von Gradle.
- Die `pom.xml` gibt es seit Blatt 8, IntelliJ erkennt sie automatisch (& JUnit 5 & JaCoCo (Blatt 10) sind dort schon eingetragen) - Wechsel zu Gradle = keinen Vorteil (für uns)

**Standard-Verzeichnisstruktur (mit unserer Abweichung):**

```
StudyBuddy/
├── src/main/java/          Produktionscode (Maven-Standard)
├── src/main/resources/     Ressourcen, z. B. build-info.properties (Maven-Standard)
├── tests/                  Tests – abweichend vom Maven-Standard src/test/java/
├── pom.xml                 Build-Konfiguration
├── .github/workflows/      CI/CD-Pipeline (GitHub Actions)
└── target/                 vom Build erzeugt (nicht in Git, steht in .gitignore)
```

**Abweichung vom Standard:** 
Unsere Tests: in `tests/` statt in `src/test/java/` (Vorgabe Blatt 9/10)
Maven findet sie trotzdem, weil in der `pom.xml` `<testSourceDirectory>tests</testSourceDirectory>` eingetragen ist.
