# Sprint 1 – Nutzung von KI-Werkzeugen

**Werkzeug:** Claude (Anthropic), Dezember 2026

## Wofür wir KI genutzt haben
- **Refactoring (Woche 8):** Vorschlag, wie `AnmeldeLogik` in `AnmeldeService`, `NutzerRepository` und `PasswortHasher` aufgeteilt werden kann (Repository- und Strategy-Pattern)
- **Clean Code (Woche 9):** Auslagern des Aussehens in `Stil`, Ersetzen von Magic Numbers durch Konstanten, JavaDoc-Vorschläge
- **Registrierung:** Entwurf der Registrieren-Seite und der Prüfregeln im `AnmeldeService`
- **Dokumentation:** Entwürfe für SOLID-Analyse, Design Patterns, Architektur-Dokument, Sprint-Planung und Retrospektive
- **Git-Hilfe:** Anleitung bei Merge, Branches und Problemen mit IntelliJ

## Wie wir die Ergebnisse geprüft haben
- Code in IntelliJ ausgeführt und alle Fälle von Hand getestet: Login, falsches Passwort, fremde Domain, Registrierung mit zu kurzem Passwort, unterschiedlichen Passwörtern und doppelter E-Mail
- Kommentare im Code selbst überarbeitet und in eigenen Worten formuliert
- Dokumentation mit unseren Anforderungen (F01, NF01 …) und Diagrammen aus den Vorwochen abgeglichen
- Diagramme gerendert und Layout selbst beurteilt (Architektur-Diagramm in der eigenen Variante behalten)

## Einschätzung
- **Hilfreich:** schneller Einstieg in Patterns und saubere Struktur; konkrete Erklärungen, *warum* etwas gegen SOLID verstößt
- **Grenzen:** KI kennt unseren Team-Kontext nicht (z. B. fehlender Sprint-Backlog aus Woche 7, Teamaufteilung) – das mussten wir selbst ergänzen
- **Wichtig für die Prüfung:** Jeder Teil des Codes muss von uns erklärt werden können; deshalb haben wir alte und neue Version Schritt für Schritt verglichen
