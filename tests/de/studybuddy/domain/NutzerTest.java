package de.studybuddy.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/*
 *  Unit Tests für Nutzer (Blatt 10, Aufgabe 2)
 *  entspricht "TrainingTest" aus dem Übungsblatt
 *  getestet wird NUR die Klasse Nutzer, ohne Service, Repository oder Hasher
 */
public class NutzerTest {

    private Nutzer nutzer;

    @BeforeEach
    public void setUp() {
        // läuft vor JEDEM Test -> jeder Test bekommt einen frischen Nutzer
        nutzer = new Nutzer("max@bht-berlin.de", "Max", "salt:hash");
    }

    // Happy Path

    @Test
    public void testNutzerMitGueltigenDaten() {
        assertEquals("max@bht-berlin.de", nutzer.getEmail());
        assertEquals("Max", nutzer.getName());
        assertEquals("salt:hash", nutzer.getPasswortHash());
    }

    @Test
    public void testNeuerNutzerStartetMitNullPunkten() {
        assertEquals(0, nutzer.getAktivitaetspunkte());
    }

    @Test
    public void testPunkteHinzufuegen() {
        nutzer.punkteHinzufuegen(10);
        nutzer.punkteHinzufuegen(5);
        assertEquals(15, nutzer.getAktivitaetspunkte());
    }

    @Test
    public void testNutzerIdsSindFortlaufend() {
        // Zähler ist static -> absolute Zahl hängt von der Reihenfolge der Tests ab
        // deshalb nur relativ prüfen: der nächste Nutzer bekommt die nächste Nummer
        Nutzer zweiter = new Nutzer("erika@bht-berlin.de", "Erika", "salt:hash");
        assertEquals(nutzer.getNutzerId() + 1, zweiter.getNutzerId());
    }

    // Grenzwerte

    @Test
    public void testKleinsterErlaubterPunktwert() {
        nutzer.punkteHinzufuegen(1);
        assertEquals(1, nutzer.getAktivitaetspunkte());
    }

    // Exceptions

    @Test
    public void testNullPunkteWirftException() {
        assertThrows(IllegalArgumentException.class, () -> nutzer.punkteHinzufuegen(0));
    }

    @Test
    public void testNegativePunkteWirftException() {
        assertThrows(IllegalArgumentException.class, () -> nutzer.punkteHinzufuegen(-5));
    }

    @Test
    public void testPunkteBleibenNachFehlerUnveraendert() {
        nutzer.punkteHinzufuegen(3);
        assertThrows(IllegalArgumentException.class, () -> nutzer.punkteHinzufuegen(-1));
        assertEquals(3, nutzer.getAktivitaetspunkte());
    }
}
