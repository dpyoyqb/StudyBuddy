# Tests

Unit- und Integrationstests mit JUnit 5 (Übungsblatt 10). Package-Struktur wie in `src/main/java/`.

```
tests/de/studybuddy/
├── SetupTest.java                      Prüft nur, ob JUnit läuft
├── domain/
│   ├── NutzerTest.java                 Unit Tests Nutzer
│   └── AvatarTest.java                 TDD-Feature F11 Standard-Avatar
├── service/
│   ├── AnmeldeServiceTest.java         Unit Tests mit FakeHasher
│   └── Pbkdf2PasswortHasherTest.java   Unit Tests Hashing (NF01)
└── integration/
    └── AnmeldeIntegrationTest.java     Service + Repository + echter Hasher zusammen
```

Ausführen: Rechtsklick auf `tests/` → *Run 'All Tests'* oder `mvn test`.
