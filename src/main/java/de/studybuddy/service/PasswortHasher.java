package de.studybuddy.service;

/*
 *  StudyBuddy – PasswortHasher.java   (Schicht: service)
 *  Design Pattern: STRATEGY
 *    Hash-Verfahren ist austauschbar.
 *    gerade PBKDF2 (im JDK eingebaut) später evtl. Argon2 (Hinweis Prof.)
 *    Wechseln: nur eine neue Klasse geschrieben (die dieses Interface umsetzt – AnmeldeService unverändert)
 *
 *  SOLID – Open/Closed (OCP): offen für neue Verfahren, geschlossen für Änderung
 */
public interface PasswortHasher {

    /** macht aus Klartext-Passwort speicherbaren Hash-Text */
    String hashErzeugen(String passwort);

    /** prüft, ob eingegebene Passwort zum gespeicherten Hash passt */
    boolean passwortPruefen(String passwort, String gespeicherterHash);
}
