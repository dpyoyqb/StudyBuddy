package de.studybuddy.domain;

/*
 *  StudyBuddy – Nutzer.java   (Schicht: domain)
 *  registrierte Person mit Hochschul-E-Mail-Adresse
 *  entspricht Klasse "Nutzer" aus Klassendiagramm v1.0 (Woche 5)
 *
 *  SOLID – Single Responsibility (SRP):
 *    Klasse hält NUR Daten eines Nutzers
 *    speichert sich nicht selbst (-> NutzerRepository) & hasht keine Passwörter
 *    vorher alles in AnmeldeLogik
 *
 *  Anforderungen: F01 (Uni-E-Mail), NF01 (nur Hash wird gespeichert)
 */
public class Nutzer {

    // neue Nutzer starten ohne Punkte –> Punkte erst für Aktivität (F12)
    private static final int STARTPUNKTE = 0;

    // fortlaufende Nummer für neue Nutzer
    // "static" = gehört der Klasse, nicht einzelnen Nutzer -> alle teilen sich Zähler
    // vorläufige Lösung: sobald Datenbank gibt -> Datenbank vergibt IDs
    private static int naechsteNutzerId = 1;

    private final int nutzerId;
    private final String email;
    private final String name;
    private final String passwortHash;   // "Salt:Hash", niemals Klartext (NF01)
    private int aktivitaetspunkte;       // nicht final: ändert mit jeder Aktivität
    private final Avatar avatar;         // Komposition: jeder Nutzer hat genau einen eigenen Teddy (F11)

    /**
     * Legt neuen Nutzer an.
     * nutzerId: automatisch vergeben (damit zwei Nutzer nie dieselbe ID)
     * @param email        normalisierte Hochschul-E-Mail-Adresse
     * @param name         Anzeigename für Begrüßung (F02)
     * @param passwortHash gespeicherter Hash im Format "Salt:Hash" (NF01)
     */
    public Nutzer(String email, String name, String passwortHash) {
        this.nutzerId = naechsteNutzerId++;
        this.email = email;
        this.name = name;
        this.passwortHash = passwortHash;
        this.aktivitaetspunkte = STARTPUNKTE;
        this.avatar = new Avatar();
    }

    /**
     * schreibt Nutzer Aktivitätspunkte gut (z.B. für hochgeladenes Dokument/ beantwortete Frage)
     * genug Punkte: Teddy-Avatar neue Accessoires freischalten (F12)
     *
     * @param punkte Anzahl neuer Punkte (muss größer 0)
     * @throws IllegalArgumentException bei 0/negativen Punkten: Punkte nur durch Aktivität steigen & nie heimlich abgezogen
     */
    public void punkteHinzufuegen(int punkte) {
        if (punkte <= 0) {
            throw new IllegalArgumentException("Es können nur positive Punkte hinzugefügt werden.");
        }
        aktivitaetspunkte += punkte;
    }

    public int getNutzerId() {
        return nutzerId;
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

    public int getAktivitaetspunkte() {
        return aktivitaetspunkte;
    }

    public Avatar getAvatar() {
        return avatar;
    }
}
