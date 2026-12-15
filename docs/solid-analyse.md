# SOLID-Analyse (Übungsblatt 8, Aufgabe 1)

## 1. Übersicht der SOLID-Prinzipien (1a)

| Prinzip | Bedeutung | Kernaussage | Beispiel aus StudyBuddy |
|---|---|---|---|
| **S**ingle Responsibility | eine Verantwortung pro Klasse | eine Klasse sollte nur einen Grund zur Änderung haben | `Nutzer` hält Daten, `NutzerRepository` speichert, `PasswortHasher` hasht |
| **O**pen/Closed | offen/geschlossen | offen für Erweiterung, geschlossen für Änderung | neue Dokumentart = neue Unterklasse von `Dokument`; neues Hash-Verfahren = neue Klasse, die `PasswortHasher` umsetzt |
| **L**iskov Substitution | Ersetzbarkeit | ein Objekt einer Unterklasse muss überall einsetzbar sein, wo die Oberklasse erwartet wird (ohne dass sich das Programm falsch verhält) | überall, wo ein `Dokument` erwartet wird (z. B. `Lernbereich.dokumentHinzufuegen(Dokument)`), funktioniert auch eine `Altklausur`/ `Notiz`, weil die Unterklassen nur Attribute ergänzen & kein geerbtes Verhalten verbieten |
| **I**nterface Segregation | kleine Interfaces | Klassen sollen nicht von Methoden abhängen, die sie gar nicht brauchen (lieber mehrere kleine, passgenaue Interfaces als ein großes) | `MoodleSchnittstelle` hat nur `skripteImportieren()`; `PasswortHasher` nur `hashErzeugen()` & `passwortPruefen()` |
| **D**ependency Inversion | Abhängigkeit umkehren | Klassen hängen von Abstraktionen ab, nicht von konkreten Klassen | `AnmeldeService` bekommt `NutzerRepository` und `PasswortHasher` (Interfaces) über den Konstruktor |

> Quelle: Skript Kapitel 6.9 (DRY, SRP) + eigene Recherche

## 2. SOLID im Klassendiagramm v1.0 und im Code prüfen (1b)

### SRP – Single Responsibility
- **Verstoß im Code (Stand Okt. 2026):** `AnmeldeLogik` hatte drei Aufgaben gleichzeitig:
  1. Regeln prüfen (Uni-Domain, Passwort richtig?)
  2. Nutzer speichern (zwei `HashMap`s: E-Mail -> Hash und E-Mail -> Name)
  3. Passwörter hashen (PBKDF2)
  → drei Gründe zur Änderung, z.B. Datenbank statt HashMap **/** Argon2 statt PBKDF2
- **Verstoß im Diagramm:** Die Klasse `Nutzer` hat im Klassendiagramm die Methoden `registrieren()` & `anmelden()`. Ein Nutzer müsste sich dann selbst prüfen & speichern.
- **Befolgt:** `AnmeldeFenster` & `AnmeldeLogik` waren schon getrennt (Oberfläche <-> Logik).
- **Abgrenzung:** `Nutzer.punkteHinzufuegen()` ist kein Verstoß –> die Regel („nur positive Punkte“) betrifft ausschließlich die eigenen Daten des Nutzers.

### OCP – Open/Closed
- **Befolgt:** Die Vererbung `Dokument` -> `Notiz`, `Altklausur`, `Vorlesungsunterlage` erlaubt neue Dokumentarten ohne Änderung an `Dokument`.
- **Enum `UnterlagenArt`:** Streng genommen nicht OCP-konform (für eine neue Art (z. B. `UEBUNGSBLATT`) muss das Enum geändert werden). Das ist hier aber vertretbar. Die Arten unterscheiden sich nur im Namen, nicht im Verhalten & eine eigene Unterklasse pro Art wäre unnötig komplex (KISS). Kritisch würde es erst, wenn an vielen Stellen `switch (art)` stünde.

### LSP – Liskov Substitution
- **Befolgt:** Die Unterklassen von `Dokument` ergänzen nur Attribute (`semester`, `pruefer`, `stichworte` …) & überschreiben keine Methode so, dass sie sich anders verhält. `herunterladen()`/`frageHinzufuegen()` funktionieren für jede Dokumentart gleich.
- **Gleiches gilt für die Interfaces:** `InMemoryNutzerRepository` & `Pbkdf2PasswortHasher` können ihre Interfaces vollständig ersetzen.

### ISP – Interface Segregation
- **Befolgt:** Unsere Interfaces sind klein & haben genau eine Aufgabe. Ein `DatenbankNutzerRepository` muss später nur drei Methoden umsetzen, nichts Fremdes wie z.B. Dokumente.

### DIP – Dependency Inversion
- **Befolgt im Diagramm:** `MoodleSchnittstelle` (Interface) mit `MoodleApiAdapter`: den Rest kennt nur das Interface & kann ohne echtes Moodle getestet werden.
- **Verstoß im Code:** `AnmeldeLogik` erzeugte ihre `HashMap`s selbst (`new HashMap<>()`), also eine konkrete Speicherung fest eingebaut.

## 3. Verbesserungen (1c)

| Verstoß | Verbesserung | umgesetzt in |
|---|---|---|
| `AnmeldeLogik` macht Prüfen + Speichern + Hashen (SRP) | aufgeteilt in `AnmeldeService`, `NutzerRepository`, `PasswortHasher` | `src/main/java/de/studybuddy/...` |
| Speicherung fest eingebaut (DIP) | `NutzerRepository` als Interface, `InMemoryNutzerRepository` als erste Umsetzung, Übergabe per Konstruktor | `service/AnmeldeService.java` |
| Hash-Verfahren fest eingebaut (OCP) | `PasswortHasher` als Interface (Strategy), `Pbkdf2PasswortHasher` als Umsetzung | `service/PasswortHasher.java` |
| `Nutzer.registrieren()/anmelden()` im Diagramm (SRP) | im Klassendiagramm v1.1 aus `Nutzer` entfernen & in eine neue Klasse `AnmeldeService` verschieben, dazu `NutzerRepository` als Interface ergänzen | `docs/uml/klassendiagramm-v1.1.puml` (später) |

**Fazit:** Unser Klassendiagramm war in Bezug auf Vererbung (OCP, LSP) & die Moodle-Schnittstelle (DIP, ISP) schon gut aufgebaut. Die größten Verstöße lagen im ersten Code: `AnmeldeLogik` hat alles selbst gemacht & war deshalb schwer zu ändern & zu testen. Durch die Aufteilung in drei Klassen mit Interfaces können wir jetzt die Speicherung & das Hash-Verfahren austauschen, ohne die Anmeldelogik anzufassen (und in Blatt 10 jede Klasse einzeln testen).
