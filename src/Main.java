/*
 * StudyBuddy – Main.java
 * zum Ausführen auf den grünen Pfeil neben "main" klicken
 * Programm besteht aus drei Dateien:
 *    Main.java -> startet alles (diese Datei)
 *    AnmeldeLogik.java -> prüft E-Mail und Passwort (macht die "Denkarbeit")
 *    AnmeldeFenster.java -> zeigt das Fenster an (das, was man sieht)
 *
 * durch das Trennen von Logik & Ansicht (Anmeldefenster) können die Bereiche unabhängig voneinander verbessert/korrigiert/verändert werden.
 */
public class Main {

    public static void main(String[] args) {

        // 1. Logik erzeugen (merkt sich alle Nutzer)
        AnmeldeLogik logik = new AnmeldeLogik();

        // 2. Testkonto anlegen
        // noch keine Registrierungen (Datenbank) - Testaccount angelegt
        //    Mit Testaccount: anmelden zum Testen der Funktion
        //      E-Mail: test@bht-berlin.de
        //      Passwort: StudyBuddy2026!
        logik.registrieren("test@bht-berlin.de", "Test", "StudyBuddy2026!");

        // 3. Fenster erzeugen & anzeigen.
        //Fenster muss Logik mitgegeben, damit bei Klick auf "Anmelden" Prüfung aufgerufen werden kann
        AnmeldeFenster fenster = new AnmeldeFenster(logik);
        fenster.setVisible(true);
    }
}
