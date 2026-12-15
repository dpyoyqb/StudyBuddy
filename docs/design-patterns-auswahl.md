# Design Patterns – Auswahl (Übungsblatt 8, Aufgabe 2)

## 1. Recherche (2a)

| Pattern | Wofür | Möglicher Einsatz in StudyBuddy |
|---|---|---|
| Strategy | Algorithmen austauschbar machen | Passwort-Hashing: PBKDF2 heute, Argon2 später (NF01) |
| Observer | andere Objekte bei Zustandsänderung benachrichtigen | Wenn die Aktivitätspunkte eines `Nutzer`s steigen, wird der `Avatar` benachrichtigt und prüft, ob ein neues Accessoire freigeschaltet wird (F12) |
| Factory | Objekterstellung kapseln | Eine `DokumentFactory` erzeugt beim Hochladen je nach Auswahl eine `Notiz`, `Altklausur` oder `Vorlesungsunterlage` – der Upload-Code muss die Unterklassen nicht kennen |
| Repository | Datenzugriff kapseln | `NutzerRepository`: Nutzer speichern und per E-Mail finden |

## 2. Gewählte Patterns (2b)

### Pattern 1: Repository → `NutzerRepository`
- **Beteiligte Klassen:** `NutzerRepository` (Interface), `InMemoryNutzerRepository` (Umsetzung), `AnmeldeService` (nutzt es), `Nutzer` (wird gespeichert)
- **Zusammenarbeit:** `AnmeldeService` ruft nur `speichern()`, `findeNachEmail()` und `existiert()` auf. Welche Speicherung dahinter steckt, entscheidet allein `Main`.
- **Gelöstes Problem:** Die Speicherung war fest in `AnmeldeLogik` eingebaut. Für eine spätere Datenbank hätte man die Anmeldelogik umschreiben müssen.
- **Diagramm:** `pattern-repository.png` (Quelle: `uml/pattern-repository.puml`)

### Pattern 2: Strategy → `PasswortHasher`
- **Beteiligte Klassen:** `PasswortHasher` (Interface = Strategie), `Pbkdf2PasswortHasher` (konkrete Strategie), `AnmeldeService` (Kontext), später `Argon2PasswortHasher`
- **Zusammenarbeit:** `AnmeldeService` bekommt über den Konstruktor irgendeinen `PasswortHasher` und ruft beim Registrieren `hashErzeugen()` und beim Anmelden `passwortPruefen()` auf. Wie gehasht wird, weiß nur die konkrete Strategie. `Main` entscheidet, welche Strategie eingesetzt wird.
- **Gelöstes Problem:** NF01 nennt bcrypt und Argon2 als mögliche Verfahren, wir nutzen PBKDF2, weil es im JDK enthalten ist. Ohne Strategy müssten wir für einen Wechsel den Hash-Code mitten in der Anmeldelogik ersetzen. Jetzt reicht eine neue Klasse und eine Zeile in `Main`.
- **Diagramm:** `pattern-strategy.png` (Quelle: `uml/pattern-strategy.puml`)

## 3. Reflexion (2c)

**1. Warum diese Patterns?**
Beide passen genau zu unserer ersten User Story (Anmeldung) und lösen die Verstöße aus der SOLID-Analyse (SRP, DIP, OCP). Außerdem betreffen sie die Sicherheitsanforderung NF01, die für eine Plattform mit Hochschul-Accounts besonders wichtig ist.

**2. Erwartete Vorteile**
- *Wartbarkeit:* Jede Klasse hat eine klare Aufgabe; Fehler beim Hashen oder Speichern findet man in genau einer Datei.
- *Erweiterbarkeit:* Datenbank oder Argon2 kommen als neue Klasse dazu, `AnmeldeService` bleibt unverändert.
- *Testbarkeit:* In Blatt 10 können wir `AnmeldeService` mit dem `InMemoryNutzerRepository` testen, ganz ohne Datenbank. Für schnelle Tests könnte man sogar einen einfachen Test-Hasher übergeben, statt jedes Mal 210.000 PBKDF2-Durchläufe abzuwarten.

**3. Nachteile**
- mehr Dateien und Interfaces für wenig Code (bei drei Klassen wirkt das übertrieben)
- Der Ablauf ist schwerer nachzuvollziehen: Man sieht in `AnmeldeService` nicht direkt, welche Umsetzung tatsächlich läuft, sondern muss in `Main` nachsehen.
