# Sprint 8–9: Implementierungsplan (Übungsblatt 8, Aufgabe 5a)

## Sprint-Backlog

Ein Sprint-Backlog aus Woche 7 ist im Repository nicht dokumentiert. Deshalb leiten wir ihn hier aus den **Muss-Anforderungen** der Anforderungsliste (`docs/anforderungen/StudyBuddy_Anforderungsliste.xlsx`) ab und sortieren nach Abhängigkeit: Ohne Anmeldung gibt es keinen Nutzer, ohne Nutzer kein Hochladen und keine Lernbereiche.

| Reihenfolge | Anforderung | Priorität | Sprint |
|---|---|---|---|
| 1 | F01 + NF01 – Anmeldung mit Hochschul-E-Mail, Passwörter nur gehasht | Muss | **8–9** |
| 2 | F01 – Registrierung mit Hochschul-E-Mail (Oberfläche) | Muss | **8–9** |
| 3 | F11 – Standard-Avatar (Teddybär) für jeden Nutzer | Muss | später |
| 4 | F03–F05 + NF04 – Dokumente hochladen und teilen, Rechte bestätigen | Muss | später |
| 5 | F08–F09 – geschützte Lernbereiche mit Einladungslink | Muss | später |

## Ausgewählte Features

### 1. User Story: F01 – Anmelden mit Hochschul-E-Mail
„Als Studierende möchte ich mich mit meiner Hochschul-E-Mail-Adresse anmelden, damit nur Hochschulangehörige Zugriff auf StudyBuddy haben.“
*(In der Anforderungsliste steht F01 als „Das System muss …“ – hier als User Story umformuliert.)*
- **Priorität:** A (Must have) – F01 und NF01 sind „Muss“; die Teddy-Begrüßung F02 ist nur „Kann“, läuft aber schon mit
- **Anforderungen:** F01, NF01 (+ F02) · Lastenheft LF10
- **Use Case / Verhalten:** Sequenzdiagramm 1 „Anmeldung mit Hochschul-E-Mail“ (`docs/sequenzdiagramm-1.png`)
- **Beteiligte Klassen:** `Nutzer` (Klassendiagramm v1.0), `NutzerRepository` (in Reflexion Woche 6 als „NutzerSpeicher“ notiert), `AnmeldeService`, `PasswortHasher`, `AnmeldeFenster`
- **Geschätzter Aufwand:** 1–2 Tage (Grundfunktion seit Okt. 2026 vorhanden, in Woche 8 auf die Schichtenarchitektur umgebaut)

### 2. User Story: F01 – Registrieren mit Hochschul-E-Mail
„Als neue Studierende möchte ich mir mit meiner Hochschul-E-Mail-Adresse ein Konto anlegen, damit ich StudyBuddy nutzen kann.“
- **Priorität:** A (Must have)
- **Anforderungen:** F01, NF01 · Lastenheft LF10
- **Beteiligte Klassen:** `AnmeldeService.registrieren()` existiert schon (prüft Domain und doppelte E-Mails) → es fehlt die Registrieren-Seite im `AnmeldeFenster`
- **Geschätzter Aufwand:** 2 Tage

## Definition of Done
Eine User Story gilt als „Done“, wenn:
- [ ] Code ist implementiert und kompiliert
- [ ] Grundfunktion ist lauffähig
- [ ] Code folgt SOLID-Prinzipien (dokumentiert in Kommentaren)
- [ ] Mind. 1 Design Pattern ist umgesetzt
- [ ] Code ist im Git-Repository committed
- [ ] Pull Request wurde von mindestens einem anderen Teammitglied reviewt (siehe `WORKFLOW.md`)
