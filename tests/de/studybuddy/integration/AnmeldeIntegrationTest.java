package de.studybuddy.integration;

import de.studybuddy.domain.Nutzer;
import de.studybuddy.repository.InMemoryNutzerRepository;
import de.studybuddy.repository.NutzerRepository;
import de.studybuddy.service.AnmeldeService;
import de.studybuddy.service.Pbkdf2PasswortHasher;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/*
 *  Integration Tests (Blatt 10, Aufgabe 3)
 *  entspricht "TrainingsManagerIntegrationTest" aus dem Übungsblatt
 *
 *  hier arbeiten die ECHTEN Klassen zusammen (genau so wie in Main.java):
 *    AnmeldeService + InMemoryNutzerRepository + Pbkdf2PasswortHasher + Nutzer
 */
public class AnmeldeIntegrationTest {

    private NutzerRepository repository;
    private AnmeldeService service;

    @BeforeEach
    public void setUp() {
        repository = new InMemoryNutzerRepository();
        service = new AnmeldeService(repository, new Pbkdf2PasswortHasher());
    }

    @Test
    public void testRegistrieren_DannAnmelden_GibtGleichenNutzerZurueck() {
        // Arrange
        service.registrieren("max@bht-berlin.de", "Max", "geheim123");

        // Act
        Nutzer angemeldet = service.anmelden("max@bht-berlin.de", "geheim123");

        // Assert
        assertNotNull(angemeldet);
        assertEquals("Max", angemeldet.getName());
        assertEquals("max@bht-berlin.de", angemeldet.getEmail());
    }

    @Test
    public void testRegistrieren_EchterHasher_SpeichertKeinenKlartext() {
        service.registrieren("max@bht-berlin.de", "Max", "geheim123");

        String gespeicherterHash = repository.findeNachEmail("max@bht-berlin.de").getPasswortHash();
        assertFalse(gespeicherterHash.contains("geheim123"));
        assertTrue(gespeicherterHash.contains(":"), "Format Salt:Hash");
    }

    @Test
    public void testAnmelden_FalschesPasswortUndUnbekannteEmail_GebenGleichesErgebnis() {
        // Akzeptanzkriterium Sprint 1: Meldung verrät nicht, welche E-Mails registriert sind
        service.registrieren("max@bht-berlin.de", "Max", "geheim123");

        Nutzer falschesPasswort = service.anmelden("max@bht-berlin.de", "falsch123");
        Nutzer unbekannteEmail = service.anmelden("niemand@bht-berlin.de", "geheim123");

        assertNull(falschesPasswort);
        assertNull(unbekannteEmail);
    }

    @Test
    public void testAnmelden_AndereSchreibweiseDerEmail_Funktioniert() {
        service.registrieren("max@bht-berlin.de", "Max", "geheim123");
        assertNotNull(service.anmelden("  MAX@bht-berlin.DE ", "geheim123"));
    }

    @Test
    public void testRegistrieren_DoppelteEmail_WirdAbgelehntUndAltesKontoBleibt() {
        service.registrieren("max@bht-berlin.de", "Max", "geheim123");

        // gleiche Adresse, nur anders geschrieben
        assertThrows(IllegalArgumentException.class,
                () -> service.registrieren("Max@BHT-Berlin.de", "Angreifer", "anderes123"));

        // altes Passwort funktioniert noch, Konto wurde nicht überschrieben
        Nutzer angemeldet = service.anmelden("max@bht-berlin.de", "geheim123");
        assertNotNull(angemeldet);
        assertEquals("Max", angemeldet.getName());
        assertNull(service.anmelden("max@bht-berlin.de", "anderes123"));
    }

    @Test
    public void testMehrereNutzer_HabenUnterschiedlicheIdsUndHashes() {
        service.registrieren("max@bht-berlin.de", "Max", "geheim123");
        service.registrieren("erika@bht-berlin.de", "Erika", "geheim123");

        Nutzer max = repository.findeNachEmail("max@bht-berlin.de");
        Nutzer erika = repository.findeNachEmail("erika@bht-berlin.de");

        assertNotEquals(max.getNutzerId(), erika.getNutzerId());
        // gleiches Passwort, aber verschiedenes Salt -> verschiedener Hash
        assertNotEquals(max.getPasswortHash(), erika.getPasswortHash());
        // jeder kommt nur mit seinem eigenen Konto rein
        assertEquals("Erika", service.anmelden("erika@bht-berlin.de", "geheim123").getName());
    }
}
