# Technologie-Stack (Übungsblatt 8, Aufgabe 3c)

| Komponente | Technologie | Begründung |
|---|---|---|
| Programmiersprache | Java 17 | Teamentscheidung (Okt. 2026), im Studium vermittelt, plattformunabhängig |
| UI-Framework | Java Swing | im JDK enthalten, keine Installation nötig, das Anmeldefenster läuft schon damit. Nur für Desktop – siehe offene Punkte im Architektur-Dokument |
| Datenbank | vorerst keine (In-Memory), später SQLite | Für den Prototyp reicht der Arbeitsspeicher. SQLite speichert alles in einer einzigen Datei und braucht keinen eigenen Server – passend für eine Desktop-Anwendung. Dank Repository Pattern ist der Wechsel nur eine neue Klasse. |
| Build-Tool | Maven | verbreitet, IntelliJ erkennt `pom.xml` automatisch, JUnit/JaCoCo per Eintrag (Blatt 10) |
| Testing-Framework | JUnit 5 | Standard für Java, in Blatt 10 vorgegeben |
| Passwort-Hashing | PBKDF2-HMAC-SHA256 (JDK) | NF01, keine Zusatzbibliothek nötig, 210.000 Iterationen nach OWASP-Empfehlung |
| Diagramme | PlantUML | siehe `uml-tool-auswahl.md` |
| Versionsverwaltung | Git + GitHub | siehe `WORKFLOW.md` |

## Abgleich mit den nicht-funktionalen Anforderungen

- **NF01 (Passwörter gehasht):** erfüllt mit PBKDF2, über das Strategy-Pattern auf Argon2/bcrypt umstellbar
- **NF02 (HTTPS/TLS):** Für die aktuelle Desktop-Anwendung ohne Server noch nicht relevant, weil keine Daten übers Netz gehen. Sobald Nutzer Dokumente miteinander teilen, braucht es einen Server – dann muss die Verbindung per TLS verschlüsselt sein.
- **NF03 (DSGVO):** Wir speichern nur die nötigsten Daten (E-Mail, Name, Passwort-Hash – Datenminimierung). Löschen von Konto und Daten (LF80) ist noch offen.
- **Plattform (NF06):** Java/Swing läuft auf Windows, macOS und Linux. Auf Smartphones läuft Swing nicht – die Anforderung „auch auf mobilen Geräten nutzbar“ ist damit noch nicht erfüllt.
