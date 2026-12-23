package de.studybuddy.service;

import de.studybuddy.domain.Nutzer;
import de.studybuddy.repository.InMemoryNutzerRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/*
 *  Unit Tests für AnmeldeService (Blatt 10, Aufgabe 2)
 *
 *  Service ISOLIERT getestet -> ersetzen des echten PBKDF2-Hasher durch einfachen Fake
 *  geht nur, weil AnmeldeService vom Interface PasswortHasher abhängt
 *  echte Zusammenspiel prüft AnmeldeIntegrationTest
 */
public class AnmeldeServiceTest {

    /** Fake-Strategie: kein echtes Hashen, nur damit der Service etwas zum Speichern hat. */
    private static class FakeHasher implements PasswortHasher {
        @Override
        public String hashErzeugen(String passwort) {
            return "fake:" + passwort;
        }

        @Override
        public boolean passwortPruefen(String passwort, String gespeicherterHash) {
            return gespeicherterHash.equals("fake:" + passwort);
        }
    }

    private InMemoryNutzerRepository repository;
    private AnmeldeService service;

    @BeforeEach
    public void setUp() {
        repository = new InMemoryNutzerRepository();
        service = new AnmeldeService(repository, new FakeHasher());
    }

    // istUniEmail: Happy Path

    @Test
    public void testUniEmailWirdErkannt() {
        assertTrue(service.istUniEmail("max@bht-berlin.de"));
    }

    @Test
    public void testSubdomainIstErlaubt() {
        assertTrue(service.istUniEmail("max@studi.bht-berlin.de"));
    }

    @Test
    public void testGrossschreibungUndLeerzeichenSpielenKeineRolle() {
        assertTrue(service.istUniEmail("  Max@BHT-Berlin.DE "));
    }

    // istUniEmail: Grenzfälle

    @Test
    public void testFremdeDomainWirdAbgelehnt() {
        assertFalse(service.istUniEmail("max@gmail.com"));
    }

    @Test
    public void testAehnlicheDomainOhnePunktWirdAbgelehnt() {
        // ohne den Punkt-Check im Service würde "evilbht-berlin.de" durchrutschen
        assertFalse(service.istUniEmail("max@evilbht-berlin.de"));
    }

    @Test
    public void testUniDomainAlsTeilEinerFremdenDomainWirdAbgelehnt() {
        assertFalse(service.istUniEmail("max@bht-berlin.de.evil.com"));
    }

    @Test
    public void testOhneLokalenTeilWirdAbgelehnt() {
        assertFalse(service.istUniEmail("@bht-berlin.de"));
    }

    @Test
    public void testOhneAtZeichenWirdAbgelehnt() {
        assertFalse(service.istUniEmail("max.bht-berlin.de"));
    }

    @Test
    public void testZweiAtZeichenWerdenAbgelehnt() {
        assertFalse(service.istUniEmail("max@evil.com@bht-berlin.de"));
    }

    // ---------- registrieren ----------

    @Test
    public void testRegistrierenSpeichertNormalisiert() {
        service.registrieren("  Max@BHT-Berlin.de ", "  Max  ", "geheim123");

        Nutzer gespeichert = repository.findeNachEmail("max@bht-berlin.de");
        assertNotNull(gespeichert);
        assertEquals("Max", gespeichert.getName());
    }

    @Test
    public void testRegistrierenSpeichertNurHash() {
        // NF01: Klartext darf nicht gespeichert werden, nur das, was der Hasher liefert
        service.registrieren("max@bht-berlin.de", "Max", "geheim123");
        assertEquals("fake:geheim123", repository.findeNachEmail("max@bht-berlin.de").getPasswortHash());
    }

    @Test
    public void testPasswortMitGenauMindestlaengeIstErlaubt() {
        String achtZeichen = "a".repeat(AnmeldeService.MIN_PASSWORT_LAENGE);
        service.registrieren("max@bht-berlin.de", "Max", achtZeichen);
        assertTrue(repository.existiert("max@bht-berlin.de"));
    }

    @Test
    public void testPasswortEinZeichenZuKurzWirftException() {
        String siebenZeichen = "a".repeat(AnmeldeService.MIN_PASSWORT_LAENGE - 1);
        assertThrows(IllegalArgumentException.class,
                () -> service.registrieren("max@bht-berlin.de", "Max", siebenZeichen));
    }

    @Test
    public void testLeererNameWirftException() {
        assertThrows(IllegalArgumentException.class,
                () -> service.registrieren("max@bht-berlin.de", "   ", "geheim123"));
    }

    @Test
    public void testNullNameWirftException() {
        assertThrows(IllegalArgumentException.class,
                () -> service.registrieren("max@bht-berlin.de", null, "geheim123"));
    }

    @Test
    public void testNullPasswortWirftException() {
        assertThrows(IllegalArgumentException.class,
                () -> service.registrieren("max@bht-berlin.de", "Max", null));
    }

    @Test
    public void testFremdeDomainBeimRegistrierenWirftException() {
        assertThrows(IllegalArgumentException.class,
                () -> service.registrieren("max@gmail.com", "Max", "geheim123"));
        assertFalse(repository.existiert("max@gmail.com"));
    }

    // anmelden

    @Test
    public void testAnmeldenMitRichtigemPasswort() {
        service.registrieren("max@bht-berlin.de", "Max", "geheim123");
        Nutzer angemeldet = service.anmelden("max@bht-berlin.de", "geheim123");
        assertNotNull(angemeldet);
        assertEquals("Max", angemeldet.getName());
    }

    @Test
    public void testAnmeldenMitFalschemPasswortGibtNull() {
        service.registrieren("max@bht-berlin.de", "Max", "geheim123");
        assertNull(service.anmelden("max@bht-berlin.de", "falsch123"));
    }

    @Test
    public void testAnmeldenMitUnbekannterEmailGibtNull() {
        assertNull(service.anmelden("niemand@bht-berlin.de", "geheim123"));
    }
}
