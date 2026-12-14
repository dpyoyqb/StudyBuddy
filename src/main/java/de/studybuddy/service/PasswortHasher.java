package de.studybuddy.service;

/*
 * =====================================================================
 *  StudyBuddy – PasswortHasher.java   (Schicht: service)
 * =====================================================================
 *  Design Pattern: STRATEGY
 *    Das Hash-Verfahren ist austauschbar. Heute PBKDF2 (im JDK eingebaut),
 *    später evtl. Argon2 oder bcrypt (so steht es in NF01).
 *    Zum Wechseln wird nur eine neue Klasse geschrieben, die dieses
 *    Interface umsetzt – AnmeldeService bleibt unverändert.
 *
 *  SOLID – Open/Closed (OCP): offen für neue Verfahren, geschlossen für Änderung.
 * =====================================================================
 */
public interface PasswortHasher {

    /** Macht aus einem Klartext-Passwort einen speicherbaren Hash-Text. */
    String hashErzeugen(String passwort);

    /** Prüft, ob das eingegebene Passwort zum gespeicherten Hash passt. */
    boolean passwortPruefen(String passwort, String gespeicherterHash);
}
