# Reflexion Woche 11: Buildmanagement & CI/CD

## Was gut lief
- Maven war schon seit dem 8. Blatt da & JUnit & JaCoCo seit dem 10. Blatt
- für das 11. Blatt musste also nichts neu aufgebaut werden, sondern nur erweitert
- Der lokale Build lief direkt beim 1. Versuch durch, d.h.: 44 Tests grün, Quality Gate bestanden, JAR startet
- Die Pipeline war auch direkt beim 1. Lauf grün (48 Sek.). Ab sofort läuft bei jedem Push automatisch derselbe Ablauf wie lokal.
- Die Tests brauchen keine Oberfläche (da die Swing-UI nicht in den Tests ist). Deswegen laufen sie auf dem Github Server ohne Bildschirm. Die Trennung in unterschiedliche Schichten hat sich somit hier gelohnt.

## Herausforderungen und Lösungen
- Die Tests vom 10. Blatt lagen (zum Zeitpunkt der Bearbeitung) nur auf "feature-tests" (& nicht auf main). Eine Pipeline direkt auf main hätte somit nur den Platzhalter geprüft. 
  Deswegen ist "feature-cicd" aufgebaut auf "feature-tests" und wir müssen auf die Reihenfolge beim Mergen achten!
- Eine versehentlich entstandene Datei im Projektordner (Rest einer Commit Nachricht) wurde mit git status erkannt. Deswegen mussten die gewünschten Dateien gezielt mit git add hinzugefügt werden.
- Die Vorlage nutzt Gradle & upload-artifact@v3. Beides haben wir angepasst, da wir Maven nutzen. 
  Die Befehle wurden angepasst und statt build/ target/ als Ordner eingetragen.
  Auch upload-artifact@v3 wurde auf v4 umgestellt, da bei Github v3 abgeschaltet wurde.

## Lessons Learned
- vor dem Commit immer mit git status prüfen (erkennbar, ob eine ungewünschte Datei dabei ist)
- Vorlagen müssen auch geprüft werden! Versionen & Pfade passen nicht immer zum eigenen Projekt.

## Nutzen für unser Projekt
- alle im Team erkennen direkt am Badge und im Pull Request, ob der aktuelle Stand in Ordnung ist. Dadurch werden die Reviews erleichtert.

## Ausblick
- PRs werden nur noch nach main gemergt, wenn die Pipeline grün ist. Das lässt sich auf Github mit Branch-Schutzregeln "erzwingen".

## KI-Nutzung
- Unterstützung durch Claude beim Erstellen von: ci.yml, pom.xml-Erweiterung und den Dokumentations-Vorlagen
- Unterstützung bei Fehlern/Problemen durch Claude
- Alles wurde aber lokal und in der Pipeline selbst getestet.