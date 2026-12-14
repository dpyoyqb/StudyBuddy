package de.studybuddy.repository;

import de.studybuddy.domain.Nutzer;

import java.util.HashMap;
import java.util.Map;

/*
 *  StudyBuddy – InMemoryNutzerRepository.java   (Schicht: repository)
 *  erste, einfache Umsetzung NutzerRepository:
 *  Nutzer liegen nur im Arbeitsspeicher -> nach Beenden: alles weg
 *  reicht für Prototyp & ideal für Tests (Blatt 10)
 *
 *  vorher: 2 HashMaps direkt in AnmeldeLogik (E-Mail->Hash, E-Mail->Name)
 *  jetzt: 1 Map E-Mail -> Nutzer-Objekt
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
