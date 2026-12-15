package de.studybuddy.repository;

import de.studybuddy.domain.Nutzer;

/*
 *  StudyBuddy – NutzerRepository.java   (Schicht: repository)
 *  Design Pattern: REPOSITORY
 *    kapselt Datenzugriff.
 *    Restprogramm weiß nicht, ob Nutzer im Arbeitsspeicher, in einer Datei/ in einer Datenbank liegen
 *
 *  SOLID – Dependency Inversion (DIP):
 *    AnmeldeService hängt von INTERFACE ab, nicht von konkreten Klasse
 *    später kommt z. B. ein DatenbankNutzerRepository dazu ohne, dass AnmeldeService geändert werden muss (Open/Closed)
 *
 *  Klassendiagramm (Reflexion Woche 6) noch als "NutzerSpeicher" notiert.
 */
public interface NutzerRepository {

    /** Speichert einen Nutzer (überschreibt einen vorhandenen mit gleicher E-Mail). */
    void speichern(Nutzer nutzer);

    /** Sucht einen Nutzer per E-Mail. Gibt null zurück, wenn es ihn nicht gibt. */
    Nutzer findeNachEmail(String email);

    /** true, wenn die E-Mail schon registriert ist. */
    boolean existiert(String email);
}
