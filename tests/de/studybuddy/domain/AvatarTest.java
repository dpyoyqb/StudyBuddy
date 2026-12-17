package de.studybuddy.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertSame;

/*
 *  TDD-Feature (Blatt 10, Aufgabe 4): F11 – Standard-Avatar (Teddybär) für jeden Nutzer
 *
 *  Tests wurden ZUERST geschrieben (RED) (bevor es die Klasse Avatar gab)
 *  Klassendiagramm v1.0:  Avatar { motiv: String = "Teddybär" },  Nutzer "1" *-- "1" Avatar
 */
public class AvatarTest {

    @Test
    public void testNeuerAvatarIstTeddybaer() {
        Avatar avatar = new Avatar();
        assertEquals("Teddybär", avatar.getMotiv());
    }

    @Test
    public void testNeuerNutzerHatAvatar() {
        Nutzer nutzer = new Nutzer("max@bht-berlin.de", "Max", "salt:hash");
        assertNotNull(nutzer.getAvatar());
        assertEquals("Teddybär", nutzer.getAvatar().getMotiv());
    }

    @Test
    public void testJederNutzerHatEigenenAvatar() {
        // Komposition: Avatar gehört genau einem Nutzer, wird nicht geteilt
        Nutzer max = new Nutzer("max@bht-berlin.de", "Max", "salt:hash");
        Nutzer erika = new Nutzer("erika@bht-berlin.de", "Erika", "salt:hash");
        assertNotSame(max.getAvatar(), erika.getAvatar());
    }

    @Test
    public void testAvatarBleibtDerselbe() {
        // getAvatar() darf nicht bei jedem Aufruf einen neuen Teddy erzeugen
        Nutzer nutzer = new Nutzer("max@bht-berlin.de", "Max", "salt:hash");
        assertSame(nutzer.getAvatar(), nutzer.getAvatar());
    }
}
