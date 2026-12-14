package de.studybuddy;

import de.studybuddy.repository.InMemoryNutzerRepository;
import de.studybuddy.repository.NutzerRepository;
import de.studybuddy.service.AnmeldeService;
import de.studybuddy.service.PasswortHasher;
import de.studybuddy.service.Pbkdf2PasswortHasher;
import de.studybuddy.ui.AnmeldeFenster;

/*
 * =====================================================================
 *  StudyBuddy – Main.java
 * =====================================================================
 *  Startet die Anwendung und "steckt die Schichten zusammen":
 *    repository  ->  service  ->  ui
 *  Nur hier wird entschieden, WELCHE konkreten Klassen benutzt werden
 *  (InMemory statt Datenbank, PBKDF2 statt Argon2). Alle anderen Klassen
 *  kennen nur die Interfaces (Dependency Inversion).
 *
 *  Starten: in IntelliJ auf den grünen Pfeil neben main klicken
 *           oder: mvn compile exec:java  (siehe README)
 *  Wichtig: Arbeitsverzeichnis = Projektordner, sonst werden die Bilder
 *           aus StudyBuddy_Bilder/ nicht gefunden.
 * =====================================================================
 */
public class Main {

    public static void main(String[] args) {
        NutzerRepository repository = new InMemoryNutzerRepository();
        PasswortHasher hasher = new Pbkdf2PasswortHasher();
        AnmeldeService anmeldeService = new AnmeldeService(repository, hasher);

        // Testkonto, solange es noch keine Registrierungs-Oberfläche gibt
        //   E-Mail:   test@bht-berlin.de
        //   Passwort: StudyBuddy2026!
        anmeldeService.registrieren("test@bht-berlin.de", "Test", "StudyBuddy2026!");

        AnmeldeFenster fenster = new AnmeldeFenster(anmeldeService);
        fenster.setVisible(true);
    }
}
