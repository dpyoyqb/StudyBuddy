package de.studybuddy.domain;

/*
 *  StudyBuddy – Avatar.java   (Schicht: domain)
 *  Teddybär eines Nutzers (F11), später mit Accessoires (F12, F13)
 *  entspricht Klasse "Avatar" aus Klassendiagramm v1.0:  motiv: String = "Teddybär"
 *
 *  mit TDD entstanden (Blatt 10, Aufgabe 4): erst AvatarTest, dann diese Klasse
 *  bewusst klein gehalten: Accessoires kommen erst, wenn es dafür Tests gibt
 */
public class Avatar {

    // jeder Nutzer startet mit dem Teddy (F11)
    private static final String STANDARD_MOTIV = "Teddybär";

    private final String motiv;

    public Avatar() {
        this.motiv = STANDARD_MOTIV;
    }

    public String getMotiv() {
        return motiv;
    }
}
