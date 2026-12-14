package de.studybuddy.domain;

/*
 * =====================================================================
 *  StudyBuddy – Nutzer.java   (Schicht: domain)
 * =====================================================================
 *  Eine registrierte Person mit Hochschul-E-Mail-Adresse.
 *  Entspricht der Klasse "Nutzer" aus dem Klassendiagramm v1.0 (Woche 5).
 *
 *  SOLID – Single Responsibility (SRP):
 *    Die Klasse hält NUR die Daten eines Nutzers. Sie speichert sich nicht
 *    selbst (-> NutzerRepository) und hasht keine Passwörter
 *    (-> PasswortHasher). Vorher steckte das alles in AnmeldeLogik.
 *
 *  Anforderungen: F01 (Uni-E-Mail), NF01 (nur Hash wird gespeichert)
 * =====================================================================
 */
public class Nutzer {

    private final String email;
    private final String name;
    private final String passwortHash;   // "Salt:Hash", niemals Klartext (NF01)

    public Nutzer(String email, String name, String passwortHash) {
        this.email = email;
        this.name = name;
        this.passwortHash = passwortHash;
    }

    public String getEmail() {
        return email;
    }

    public String getName() {
        return name;
    }

    public String getPasswortHash() {
        return passwortHash;
    }

    // ✏️ DEINE AUFGABE (optional): Laut Klassendiagramm hat Nutzer noch
    //    nutzerId und aktivitaetspunkte + punkteHinzufuegen(int).
    //    Für die Login-Story brauchen wir sie noch nicht -> bewusst weggelassen
    //    (Blatt 8: "die wichtigsten Attribute, nicht alles").
}
