package de.studybuddy.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/*
 *  Unit Tests für Pbkdf2PasswortHasher (Blatt 10, Aufgabe 2)
 *  prüft die Sicherheitsanforderung NF01: Passwörter nur gehasht & gesalzen speichern
 */
public class Pbkdf2PasswortHasherTest {

    private Pbkdf2PasswortHasher hasher;

    @BeforeEach
    public void setUp() {
        hasher = new Pbkdf2PasswortHasher();
    }

    @Test
    public void testRichtigesPasswortPasstZumHash() {
        String hash = hasher.hashErzeugen("geheim123");
        assertTrue(hasher.passwortPruefen("geheim123", hash));
    }

    @Test
    public void testFalschesPasswortPasstNichtZumHash() {
        String hash = hasher.hashErzeugen("geheim123");
        assertFalse(hasher.passwortPruefen("Geheim123", hash));
    }

    @Test
    public void testHashEnthaeltKeinenKlartext() {
        String hash = hasher.hashErzeugen("geheim123");
        assertFalse(hash.contains("geheim123"));
    }

    @Test
    public void testHashHatFormatSaltDoppelpunktHash() {
        String[] teile = hasher.hashErzeugen("geheim123").split(":");
        assertEquals(2, teile.length);
    }

    @Test
    public void testGleichesPasswortErgibtUnterschiedlicheHashes() {
        // zufälliges Salt -> zwei Nutzer mit gleichem Passwort haben trotzdem verschiedene Hashes
        assertNotEquals(hasher.hashErzeugen("geheim123"), hasher.hashErzeugen("geheim123"));
    }
}
