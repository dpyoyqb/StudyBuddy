# CI/CD Pipeline (Übungsblatt 11, Aufgabe 3d und 4c)

**Plattform:** GitHub Actions, Konfiguration in `.github/workflows/ci.yml`

## Automatisierte Schritte
1. ✅ Code auschecken
2. ✅ Umgebung einrichten (JDK 17, Temurin)
3. ✅ Maven-Abhängigkeiten laden (gecacht)
4. ✅ Projekt kompilieren (`mvn clean compile`)
5. ✅ Tests ausführen (`mvn test`, 44 Tests aus Blatt 10)
6. ✅ Coverage-Report generieren (JaCoCo, in der test-Phase)
7. ✅ Quality Gate prüfen und JAR bauen (`mvn verify`)
8. ✅ Testanzahl und Coverage in der Zusammenfassung des Laufs anzeigen
9. ✅ Test-/Coverage-Reports und JAR als Artefakte speichern

## Trigger
- Bei jedem Push auf `main`
- Bei jedem Push auf Feature- und Fix-Branches (`feature-*`, `fix-*`) -> so sieht man schon vor dem Pull Request, ob alles grün ist
- Bei Pull Requests nach `main`

## Pipeline-Dauer
- Durchschnittlich: ca. 48 Sekunden (erster Lauf, 20.12.2026)

## Artefakte
Herunterladbar auf der Seite des jeweiligen Pipeline-Laufs unter „Artifacts“:
- `studybuddy-jar`: `target/studybuddy-0.1.0.jar`
- `test-und-coverage-reports`: `target/surefire-reports/` und `target/site/jacoco/`

## Links
- Pipeline-Runs: https://github.com/dpyoyqb/StudyBuddy/actions
- Letzter erfolgreicher Build: https://github.com/dpyoyqb/StudyBuddy/actions/runs/50678697249

## Erweiterte Features

### Automatische Versionierung
- Format: `[Projektversion]` + kurzer Git-Commit, z. B. `0.1.0` + `bd28059`
- Umgesetzt mit dem `buildnumber-maven-plugin`: Es liest den aktuellen Commit aus.
- Die Version steht im JAR-Manifest (`Implementation-Version`, `Implementation-Build`) und in der Build-Info-Datei `build-info.properties` (Version, Commit, Build-Zeitpunkt), die beim Build aus `src/main/resources/` befüllt wird.
- Abweichung vom Blatt-Vorschlag (`1.0.[Commit-Anzahl]`): Der Commit-Hash ist eindeutig und lässt sich direkt in GitHub nachschlagen. Eine Commit-Anzahl wäre in der Pipeline unzuverlässig, weil GitHub Actions standardmäßig nur den letzten Commit auscheckt.

### Quality Gates
- ✅ Code muss kompilieren
- ✅ Alle Tests müssen bestehen
- ✅ Line Coverage muss ≥ 50 % sein (JaCoCo-Regel `check` in der `pom.xml`, bricht `mvn verify` sonst ab)

Wie bei der Coverage-Messung in Blatt 10 sind die Swing-Oberfläche (`ui`) & `Main` ausgenommen (Begründung: `docs/testing-ergebnis.md`).

### Branch-Strategie
- `main`: stabiler, abgestimmter Stand, nur über Pull Requests (siehe `WORKFLOW.md`)
- `feature-*` / `fix-*`: Arbeits-Branches, werden bei jedem Push getestet
- Pull Requests nach `main` werden vor dem Merge getestet. Ein roter Lauf heißt: erst reparieren, dann mergen.
