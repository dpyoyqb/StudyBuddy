package de.studybuddy.repository;

import de.studybuddy.domain.Nutzer;

/*
 * =====================================================================
 *  StudyBuddy – NutzerRepository.java   (Schicht: repository)
 * =====================================================================
 *  Design Pattern: REPOSITORY
 *    Kapselt den Datenzugriff. Der Rest des Programms weiß nicht, OB die
 *    Nutzer im Arbeitsspeicher, in einer Datei oder in einer Datenbank liegen.
 *
 *  SOLID – Dependency Inversion (DIP):
 *    AnmeldeService hängt von diesem INTERFACE ab, nicht von einer
 *    konkreten Klasse. Später kommt z. B. ein DatenbankNutzerRepository
 *    dazu, ohne dass AnmeldeService geändert werden muss (Open/Closed).
 *
 *  Im Klassendiagramm (Reflexion Woche 6) noch als "NutzerSpeicher" notiert.
 * =====================================================================
 */
public interface NutzerRepository {

    /** Speichert einen Nutzer (überschreibt einen vorhandenen mit gleicher E-Mail). */
    void speichern(Nutzer nutzer);

    /** Sucht einen Nutzer per E-Mail. Gibt null zurück, wenn es ihn nicht gibt. */
    Nutzer findeNachEmail(String email);

    /** true, wenn die E-Mail schon registriert ist. */
    boolean existiert(String email);
}
