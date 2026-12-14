package de.studybuddy;

import de.studybuddy.repository.InMemoryNutzerRepository;
import de.studybuddy.repository.NutzerRepository;
import de.studybuddy.service.AnmeldeService;
import de.studybuddy.service.PasswortHasher;
import de.studybuddy.service.Pbkdf2PasswortHasher;
import de.studybuddy.ui.AnmeldeFenster;

/*
 *  StudyBuddy – Main.java
 *  startet Anwendung & steckt die Schichten zusammen:
 *    repository  ->  service  ->  ui
 *  nur hier entschieden: WELCHE konkreten Klassen benutzt (InMemory statt Datenbank, PBKDF2 statt Argon2)
 *  alle anderen Klassen kennen nur Interfaces (Dependency Inversion)
 *
 *  starten: in IntelliJ auf grünen Pfeil neben main klicken oder: mvn compile exec:java
 *  wichtig: Arbeitsverzeichnis = Projektordner, sonst werden Bilder
 *           aus StudyBuddy_Bilder/ nicht gefunden
 */
public class Main {

    public static void main(String[] args) {
        NutzerRepository repository = new InMemoryNutzerRepository();
        PasswortHasher hasher = new Pbkdf2PasswortHasher();
        AnmeldeService anmeldeService = new AnmeldeService(repository, hasher);

        // Testkonto zum schnellen Ausprobieren (Registrieren geht auch über Oberfläche)
        //   E-Mail:   test@bht-berlin.de
        //   Passwort: StudyBuddy2026!
        anmeldeService.registrieren("test@bht-berlin.de", "Test", "StudyBuddy2026!");

        AnmeldeFenster fenster = new AnmeldeFenster(anmeldeService);
        fenster.setVisible(true);
    }
}
