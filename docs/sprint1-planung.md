# Sprint 1 – Implementierungsplanung (Übungsblatt 9, Aufgabe 1)

## Ausgewählte User Stories

1. **F01 – Anmelden mit Hochschul-E-Mail** (Priorität: Muss)
   „Als Studierende möchte ich mich mit meiner Hochschul-E-Mail-Adresse anmelden, damit nur Hochschulangehörige Zugriff auf StudyBuddy haben.“
   - Akzeptanzkriterien:
     - nur Adressen mit `@bht-berlin.de` oder `@<sub>.bht-berlin.de` werden angenommen
     - Groß-/Kleinschreibung und Leerzeichen am Rand spielen keine Rolle
     - bei falscher E-Mail **oder** falschem Passwort erscheint dieselbe Meldung (verrät nicht, welche Adressen registriert sind)
     - nach erfolgreicher Anmeldung begrüßt der Teddy den Nutzer mit Namen (F02)

2. **F01 – Registrieren mit Hochschul-E-Mail** (Priorität: Muss)
   „Als neue Studierende möchte ich mir mit meiner Hochschul-E-Mail-Adresse ein Konto anlegen, damit ich StudyBuddy nutzen kann.“
   - Akzeptanzkriterien:
     - Name darf nicht leer sein
     - Passwort mindestens 8 Zeichen und zweimal gleich eingegeben
     - fremde Domains und schon registrierte E-Mails werden mit verständlicher Meldung abgelehnt
     - Passwort wird nur als Hash gespeichert (NF01)
     - nach dem Registrieren landet man auf der Anmeldeseite, die E-Mail ist schon eingetragen

Die beiden Stories bauen aufeinander auf: Ohne Registrierung gibt es keine Nutzer, die sich anmelden können.

## Tasks für Story 1 (Anmelden)
- [x] Klassen in 3 Schichten aufteilen (`AnmeldeService`, `NutzerRepository`, `PasswortHasher`) – erledigt in Woche 8 (Verantwortlich: Hannah, 90 Min.)
- [x] Klasse `Nutzer` mit `nutzerId` und Aktivitätspunkten (Verantwortlich: Hannah, 20 Min.)
- [x] Clean Code im Fenster: Konstanten `static final`, Magic Numbers durch benannte Konstanten ersetzen (Verantwortlich: Hannah, 30 Min.)
- [x] Aussehen in eigene Klasse `Stil` auslagern (SRP, DRY) (Verantwortlich: Hannah, 20 Min.)
- [x] JavaDoc für öffentliche Methoden im `AnmeldeService` (Verantwortlich: Hannah, 15 Min.)

## Tasks für Story 2 (Registrieren)
- [x] Regeln im `AnmeldeService.registrieren()`: Name nicht leer, Passwort mind. 8 Zeichen (Verantwortlich: Hannah, 15 Min.)
- [x] Registrieren-Seite im `AnmeldeFenster` mit Name, E-Mail, Passwort, Passwort-Wiederholung (Verantwortlich: Hannah, 45 Min.)
- [x] Wechsel zwischen Login- und Registrieren-Seite (Verantwortlich: Hannah, 10 Min.)
- [x] Fehlermeldungen aus dem Service in der Oberfläche anzeigen (Verantwortlich: Hannah, 10 Min.)
- [x] Code Review durch ein anderes Teammitglied (Verantwortlich: Pair 2, wird im Online-Teamtreffen am Dienstag, 15.12.2026 final festgelegt, 30 Min.)
      -> Review im Weekly am 15.12. durch alle Teammitglieder mit anschließendem Austausch

## Teamaufteilung
*Vorläufig so im Team abgesprochen (Stand 14.12.2026). Die finale Absprache erfolgt im Online-Teamtreffen am Dienstag, 15.12.2026.*
- **Pair 1:** Hannah Ribbers & Patrick Schneider → Story 1 und 2 (Hannah Driver, Patrick Navigator/Quality Control)
- **Pair 2:** Leon Rentsch & Edgar Siegler → Code Review von Pair 1, danach nächste Story (Avatar F11)
