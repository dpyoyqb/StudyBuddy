package de.studybuddy.service;

import de.studybuddy.domain.Nutzer;
import de.studybuddy.repository.NutzerRepository;

/*
 *  StudyBuddy – AnmeldeService.java   (Schicht: service)
 *  Geschäftslogik für Registrieren & Anmelden (Nachfolger von AnmeldeLogik)
 *  Use Case/ Sequenzdiagramm 1: "Anmeldung mit Hochschul-E-Mail" (LF10)
 *
 *  SOLID:
 *   - SRP: Klasse entscheidet, OB jemand sich anmelden/registrieren darf
 *          speichern -> NutzerRepository, Hashen -> PasswortHasher
 *          Anzeige -> AnmeldeFenster
 *   - DIP: beide Helfer über Konstruktor als INTERFACES herein (Constructor Injection).
 *          für Tests: so eigene Varianten übergebbar (wichtig für Blatt 10)
 *
 *  Anforderungen: F01 (nur Uni-Domain), NF01 (nur Hash speichern)
 */
public class AnmeldeService {

    // Nur E-Mail-Adressen mit dieser Endung sind erlaubt (F01)
    private static final String ERLAUBTE_DOMAIN = "bht-berlin.de";

    private final NutzerRepository repository;
    private final PasswortHasher hasher;

    public AnmeldeService(NutzerRepository repository, PasswortHasher hasher) {
        this.repository = repository;
        this.hasher = hasher;
    }

    /**
     * prüft, ob E-Mail-Adresse zur Hochschule gehört (F01)
     * erlaubt: name@bht-berlin.de und name@student.bht-berlin.de.
     */
    public boolean istUniEmail(String email) {
        String[] teile = normalisieren(email).split("@");
        if (teile.length != 2 || teile[0].isEmpty()) {
            return false;
        }
        String domain = teile[1];
        // Punkt vor Domain wichtig: sonst würde "evilbht-berlin.de" durchrutschen
        return domain.equals(ERLAUBTE_DOMAIN) || domain.endsWith("." + ERLAUBTE_DOMAIN);
    }

    /**
     * registriert neuen Nutzer
     * nur Passwort-Hash gespeichert (NF01)
     *
     * @throws IllegalArgumentException bei fremder Domain/ schon vergebener E-Mail
     */
    public void registrieren(String email, String name, String passwort) {
        String normalisiert = normalisieren(email);
        if (!istUniEmail(normalisiert)) {
            throw new IllegalArgumentException("Nur Hochschul-Adressen (@" + ERLAUBTE_DOMAIN + ") erlaubt.");
        }
        if (repository.existiert(normalisiert)) {
            throw new IllegalArgumentException("Diese E-Mail-Adresse ist bereits registriert.");
        }
        repository.speichern(new Nutzer(normalisiert, name, hasher.hashErzeugen(passwort)));
    }

    /**
     * prüft E-Mail & Passwort
     *
     * @return angemeldete Nutzer/ null bei falscher E-Mail/ falschem Passwort (bewusst nicht unterscheidbar)
     */
    public Nutzer anmelden(String email, String passwort) {
        Nutzer nutzer = repository.findeNachEmail(normalisieren(email));
        if (nutzer == null) {
            return null;
        }
        if (hasher.passwortPruefen(passwort, nutzer.getPasswortHash())) {
            return nutzer;
        }
        return null;
    }

    // DRY: Normalisieren vorher in jeder Methode einzeln
    // "Max@BHT-Berlin.de ": genauso erkannt wie "max@bht-berlin.de"
    private String normalisieren(String email) {
        return email.trim().toLowerCase();
    }
}
