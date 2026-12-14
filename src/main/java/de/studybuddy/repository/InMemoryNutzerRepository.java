package de.studybuddy.repository;

import de.studybuddy.domain.Nutzer;

import java.util.HashMap;
import java.util.Map;

/*
 * =====================================================================
 *  StudyBuddy – InMemoryNutzerRepository.java   (Schicht: repository)
 * =====================================================================
 *  Erste, einfache Umsetzung des NutzerRepository:
 *  Nutzer liegen nur im Arbeitsspeicher -> nach dem Beenden ist alles weg.
 *  Reicht für den Prototyp und ist ideal für Tests (Blatt 10).
 *
 *  Vorher: zwei HashMaps direkt in AnmeldeLogik (E-Mail->Hash, E-Mail->Name).
 *  Jetzt: eine Map E-Mail -> Nutzer-Objekt.
 * =====================================================================
 */
public class InMemoryNutzerRepository implements NutzerRepository {

    private final Map<String, Nutzer> nutzerNachEmail = new HashMap<>();

    @Override
    public void speichern(Nutzer nutzer) {
        nutzerNachEmail.put(nutzer.getEmail(), nutzer);
    }

    @Override
    public Nutzer findeNachEmail(String email) {
        return nutzerNachEmail.get(email);
    }

    @Override
    public boolean existiert(String email) {
        return nutzerNachEmail.containsKey(email);
    }
}
