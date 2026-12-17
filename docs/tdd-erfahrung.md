# TDD-Erfahrung (Übungsblatt 10, Aufgabe 4)

## Implementiertes Feature
- **Feature:** F11 – Standard-Avatar (Teddybär) für jeden Nutzer
- **Warum dieses Feature:** laut Sprint-1-Retrospektive die nächste Story & noch nicht implementiert
- **Vorlage:** Klassendiagramm v1.0 – `Avatar { motiv: String = "Teddybär" }`, Komposition `Nutzer "1" *-- "1" Avatar`
- **Tests geschrieben:** 4 (`tests/de/studybuddy/domain/AvatarTest.java`)
- **TDD-Zyklen:** 1× Red-Green-Refactor

## Ablauf

### RED
`AvatarTest` geschrieben, bevor es die Klasse `Avatar` gab:
- neuer Avatar hat das Motiv „Teddybär“
- neuer Nutzer hat einen Avatar
- zwei Nutzer haben VERSCHIEDENE Avatar-Objekte (Komposition, kein geteilter Teddy)
- `getAvatar()` liefert bei jedem Aufruf dasselbe Objekt

Ergebnis: Kompilierfehler: `Avatar`  & `Nutzer.getAvatar()` existieren nicht. Das ist gewollt.

### GREEN
- neue Klasse `domain/Avatar` mit Feld `motiv` & `getMotiv()`
- in `Nutzer`: Feld `private final Avatar avatar`, wird im Konstruktor angelegt, dazu `getAvatar()`

Ergebnis: alle 4 Tests grün, alle anderen Tests weiterhin grün

### REFACTOR
- `"Teddybär"` als benannte Konstante `STANDARD_MOTIV` statt Magic String
- Feld `avatar` als `final`, weil ein Nutzer seinen Teddy nie austauscht (nur später Accessoires)

Ergebnis: Tests immer noch grün

## Beobachtungen
- Durch den Test musste vorher überlegt werden, WAS der Ausdruck "jeder Nutzer hat einen Avatar" GENAU bedeutet.
- TDD hat das Design klein gehalten: `avatarId`, Accessoires & Freischalten aus dem Klassendiagramm wurden (bewusst) noch nicht gebaut, weil es dafür noch keinen Test gibt.
- Der Test `testJederNutzerHatEigenenAvatar` prüft direkt die Komposition aus dem Klassendiagramm –> so wird das UML-Modell überprüfbar.
- Bei der Umsetzung ungewohnt war es beabsichtigt mit einem roten Stand (nicht kompiliert) zu starten.

## Fazit
Wir würden TDD für kleine, klar definierbare Regeln wieder einsetzen, weil die Akzeptanzkriterien direkt zu Tests werden. 
Allerdings ist TDD für die Oberfläche nicht wirklich praktikabel.
