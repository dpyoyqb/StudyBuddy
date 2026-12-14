package de.studybuddy.service;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;

/*
 *  StudyBuddy – Pbkdf2PasswortHasher.java   (Schicht: service)
 *  konkrete Strategie für PasswortHasher: PBKDF2 mit HMAC-SHA256
 *  Code 1:1 aus alten AnmeldeLogik (Hilfsmethoden fürs Hashen) & nur in eigene Klasse umgezogen (SRP)
 *
 *  gespeichert:  "Salt:Hash"  (beides Base64-Text)
 *  Anforderung: NF01: Passwörter nur gehasht speichern
 */
public class Pbkdf2PasswortHasher implements PasswortHasher {

    // je mehr Wiederholungen, desto langsamer wird durchprobieren für Angreifer (210.000 = Empfehlung OWASP für PBKDF2-HMAC-SHA256)
    private static final int ITERATIONEN = 210_000;
    private static final int SALT_LAENGE_BYTES = 16;
    private static final int HASH_LAENGE_BITS = 256;
    private static final String ALGORITHMUS = "PBKDF2WithHmacSHA256";

    private final SecureRandom zufall = new SecureRandom();

    @Override
    public String hashErzeugen(String passwort) {
        byte[] salt = new byte[SALT_LAENGE_BYTES];
        zufall.nextBytes(salt);

        byte[] hash = pbkdf2(passwort, salt);

        Base64.Encoder encoder = Base64.getEncoder();
        return encoder.encodeToString(salt) + ":" + encoder.encodeToString(hash);
    }

    @Override
    public boolean passwortPruefen(String passwort, String gespeicherterHash) {
        String[] teile = gespeicherterHash.split(":");
        byte[] salt = Base64.getDecoder().decode(teile[0]);
        byte[] erwarteterHash = Base64.getDecoder().decode(teile[1]);

        byte[] neuerHash = pbkdf2(passwort, salt);

        // Vergleich in konstanter Zeit: nicht an Laufzeit ablesbar, wie viele Bytes gestimmt haben (Timing-Angriff)
        return MessageDigest.isEqual(erwarteterHash, neuerHash);
    }

    private byte[] pbkdf2(String passwort, byte[] salt) {
        try {
            PBEKeySpec bauplan = new PBEKeySpec(passwort.toCharArray(), salt, ITERATIONEN, HASH_LAENGE_BITS);
            SecretKeyFactory rechner = SecretKeyFactory.getInstance(ALGORITHMUS);
            return rechner.generateSecret(bauplan).getEncoded();
        } catch (GeneralSecurityException e) {
            // sollte nie passieren, PBKDF2 ist in jedem JDK enthalten
            throw new IllegalStateException("Hashen nicht möglich", e);
        }
    }
}
