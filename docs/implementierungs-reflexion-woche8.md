# Implementierungs-Reflexion Woche 8

## Was wurde umgesetzt?
- Code aus `src/` in vier Packages aufgeteilt: `ui`, `service`, `repository`, `domain` (3-Schichten-Architektur)
- `AnmeldeLogik` aufgeteilt in `AnmeldeService` (Regeln), `NutzerRepository` + `InMemoryNutzerRepository` (Speichern, Repository Pattern) und `PasswortHasher` + `Pbkdf2PasswortHasher` (Hashen, Strategy Pattern)
- neue Domain-Klasse `Nutzer` mit `nutzerId`, `aktivitaetspunkte` & `punkteHinzufuegen()` aus dem Klassendiagramm
- `registrieren()` lehnt jetzt fremde Domains & doppelte E-Mails ab
- Maven (`pom.xml`) mit JUnit 5 eingerichtet
- Die Anwendung läuft nach dem Umbau genauso wie vorher (Login mit Testkonto, Teddy-Begrüßung)

## Was ist für nächste Woche geplant?
- **Welche weiteren Klassen müssen implementiert werden?** Eine Registrieren-Seite im `AnmeldeFenster`, danach `Avatar` (F11), weil jeder Nutzer einen Teddy bekommen soll
- **Welche Use Cases setzen wir um?** Registrieren mit Hochschul-E-Mail (LF10), Einstieg in „Dokument hochladen & teilen“ (LF20, Aktivitätsdiagramm Woche 6)
- **Welche technischen Herausforderungen erwarten wir?** Das Fenster wird mit mehreren Seiten unübersichtlich, nach dem Beenden sind alle Nutzer weg, solange es keine Datenbank gibt, Tests mit PBKDF2 sind durch die 210.000 Iterationen langsam

## Herausforderungen in dieser Woche
- Beim `git pull` musste lokale & entfernte Historie zusammengeführt werden (Merge im Editor vim)
- IntelliJ hat die verschobenen Dateien erst nach „Invalidate Caches“ richtig angezeigt
- Package-Namen & Ordnerstruktur müssen exakt übereinstimmen, sonst kompiliert Java nicht

## Verbindung zu den Vorwochen
- **Woche 2:** Anforderungen F01 (nur Uni-Domain) & NF01 (Passwörter gehasht) -> bestimmen, *was* die Anmeldung können muss
- **Woche 5:** Klassendiagramm mit der Klasse `Nutzer` -> wurde jetzt als echte Java-Klasse umgesetzt
- **Woche 6:** Sequenzdiagramm „Anmeldung“ -> zeigte, dass ein `NutzerSpeicher` fehlt; daraus wurde das `NutzerRepository`
- **Woche 8:** Architektur und SOLID-Analyse -> der vorhandene Code wurde so umgebaut, dass er wartbar & testbar ist
