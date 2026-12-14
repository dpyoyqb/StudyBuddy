/*
 *  StudyBuddy – AnmeldeFenster.java   (Schicht: ui)
 *  Fenster: sieht der Nutzer
 *  gebaut mit "Swing" (Oberflächen-Bibliothek, in Java schon eingebaut)
 *
 *  Fenster hat 3 "Seiten", zwischen denen wir umschalten:
 *    Seite "login"         -> E-Mail, Passwort, Knopf "Anmelden"
 *    Seite "registrieren"  -> Name, E-Mail, Passwort 2x, Knopf "Konto anlegen" (F01, NF01)
 *    Seite "begruessung"   -> Teddybär winkt & sagt Hallo (F02)
 *
 *  wichtige Begriffe:
 *    JFrame     = Fenster selbst
 *    JPanel     = eine Fläche, auf die man Elemente legt
 *    JLabel     = ein Text oder Bild
 *    JTextField = ein Eingabefeld
 *    JPasswordField = Eingabefeld, das Punkte statt Buchstaben zeigt
 *    JButton    = ein Knopf
 *
 *  Architektur: Fenster spricht NUR mit AnmeldeService, nie direkt mit Repository
 *               (3-Schichten-Regel: ui -> service -> repository)
 *  Clean Code:  Aussehen (Farben, Größen, Knöpfe) liegt in Stil.java (SRP, DRY)
 */

package de.studybuddy.ui;

import de.studybuddy.domain.Nutzer;
import de.studybuddy.service.AnmeldeService;

import javax.swing.*;   // alle Swing-Bausteine (JFrame, JButton, ...)
import java.awt.*;      // Layouts

// "extends JFrame": Klasse ist ein Fenster & erbt alles, was ein normales Fenster kann
public class AnmeldeFenster extends JFrame {

    //  Fenstergröße in Pixeln
    private static final int FENSTER_BREITE = 420;
    private static final int FENSTER_HOEHE = 640;

    //  Bildbreiten in Pixeln
    private static final int LOGO_BREITE = 220;
    private static final int TEDDY_BREITE = 180;
    private static final int SCHRIFT_BEGRUESSUNG = 24;

    //  Abstände zwischen Elementen in Pixeln
    private static final int ABSTAND_KLEIN = 10;
    private static final int ABSTAND_MITTEL = 12;
    private static final int ABSTAND_GROSS = 20;

    //  Bildpfade (relativ zum Projektordner)
    private static final String LOGO_PFAD = "StudyBuddy_Bilder/Logo.png";
    private static final String TEDDY_PFAD = "StudyBuddy_Bilder/Hello.png";

    //  Namen der Seiten für den Seitenwechsler (Tippfehler im Text -> Compilerfehler statt stiller Fehler)
    private static final String SEITE_LOGIN = "login";
    private static final String SEITE_REGISTRIEREN = "registrieren";
    private static final String SEITE_BEGRUESSUNG = "begruessung";

    //  Logik aus Service-Schicht
    private final AnmeldeService anmeldeService;

    //  Felder Login-Seite (Attribute, weil Klick-Methoden sie auslesen)
    private final JTextField loginEmailFeld = new JTextField();
    private final JPasswordField loginPasswortFeld = new JPasswordField();
    private final JLabel loginMeldung = Stil.meldungsZeile();
    private final JButton anmeldenKnopf = Stil.hauptKnopf("Anmelden");

    //  Felder Registrieren-Seite
    private final JTextField regNameFeld = new JTextField();
    private final JTextField regEmailFeld = new JTextField();
    private final JPasswordField regPasswortFeld = new JPasswordField();
    private final JPasswordField regPasswortWiederholungFeld = new JPasswordField();
    private final JLabel regMeldung = Stil.meldungsZeile();

    //  Begrüßung: Name erst nach Anmeldung bekannt
    private final JLabel begruessungText = Stil.ueberschrift("Hallo!", SCHRIFT_BEGRUESSUNG);

    //  Umschalten zwischen Seiten
    private final CardLayout seitenWechsler = new CardLayout();
    private final JPanel seiten = new JPanel(seitenWechsler);


    /** baut Fenster mit allen Seiten & zeigt zuerst die Login-Seite */
    public AnmeldeFenster(AnmeldeService anmeldeService) {
        this.anmeldeService = anmeldeService;

        setTitle("StudyBuddy");
        setSize(FENSTER_BREITE, FENSTER_HOEHE);
        setLocationRelativeTo(null);               // in Bildschirmmitte öffnen
        setDefaultCloseOperation(EXIT_ON_CLOSE);   // Programm beenden, wenn man Fenster schließt

        seiten.add(loginSeiteBauen(), SEITE_LOGIN);
        seiten.add(registrierSeiteBauen(), SEITE_REGISTRIEREN);
        seiten.add(begruessungsSeiteBauen(), SEITE_BEGRUESSUNG);
        add(seiten);

        // Enter-Taste: wie Klick auf "Anmelden"
        getRootPane().setDefaultButton(anmeldenKnopf);
    }


    // =================================================================
    //  Seiten bauen
    // =================================================================

    private JPanel loginSeiteBauen() {
        JPanel seite = Stil.neueSeite();
        seite.add(Stil.bild(LOGO_PFAD, LOGO_BREITE));
        seite.add(Stil.ueberschrift("Willkommen zurück!"));
        seite.add(Box.createVerticalStrut(ABSTAND_GROSS));

        feldMitBeschriftung(seite, "Hochschul-E-Mail (@bht-berlin.de)", loginEmailFeld);
        feldMitBeschriftung(seite, "Passwort", loginPasswortFeld);
        seite.add(Box.createVerticalStrut(ABSTAND_KLEIN));

        anmeldenKnopf.addActionListener(e -> anmeldenGeklickt());   // Lambda: "wenn geklickt, dann ..."
        seite.add(anmeldenKnopf);
        seite.add(Box.createVerticalStrut(ABSTAND_KLEIN));
        seite.add(loginMeldung);

        JButton zurRegistrierung = Stil.linkKnopf("Noch kein Konto? Jetzt registrieren");
        zurRegistrierung.addActionListener(e -> seiteZeigen(SEITE_REGISTRIEREN));
        seite.add(zurRegistrierung);

        Stil.felderAusrichten(seite);
        return seite;
    }

    private JPanel registrierSeiteBauen() {
        JPanel seite = Stil.neueSeite();
        seite.add(Stil.ueberschrift("Konto anlegen"));
        seite.add(Box.createVerticalStrut(ABSTAND_GROSS));

        feldMitBeschriftung(seite, "Name (wird bei der Begrüßung angezeigt)", regNameFeld);
        feldMitBeschriftung(seite, "Hochschul-E-Mail (@bht-berlin.de)", regEmailFeld);
        feldMitBeschriftung(seite, "Passwort (mind. " + AnmeldeService.MIN_PASSWORT_LAENGE + " Zeichen)", regPasswortFeld);
        feldMitBeschriftung(seite, "Passwort wiederholen", regPasswortWiederholungFeld);
        seite.add(Box.createVerticalStrut(ABSTAND_KLEIN));

        JButton kontoAnlegenKnopf = Stil.hauptKnopf("Konto anlegen");
        kontoAnlegenKnopf.addActionListener(e -> registrierenGeklickt());
        seite.add(kontoAnlegenKnopf);
        seite.add(Box.createVerticalStrut(ABSTAND_KLEIN));
        seite.add(regMeldung);

        JButton zurueckZumLogin = Stil.linkKnopf("Schon registriert? Zur Anmeldung");
        zurueckZumLogin.addActionListener(e -> seiteZeigen(SEITE_LOGIN));
        seite.add(zurueckZumLogin);

        Stil.felderAusrichten(seite);
        return seite;
    }

    // Seite nach erfolgreicher Anmeldung (F02)
    private JPanel begruessungsSeiteBauen() {
        JPanel seite = Stil.neueSeite();
        seite.add(Box.createVerticalStrut(ABSTAND_GROSS));
        seite.add(Stil.bild(TEDDY_PFAD, TEDDY_BREITE));
        seite.add(Box.createVerticalStrut(ABSTAND_MITTEL));
        seite.add(begruessungText);
        seite.add(new JLabel("Schön, dass du da bist. Lass uns gemeinsam lernen!"));
        seite.add(Box.createVerticalStrut(ABSTAND_GROSS));

        JButton abmeldenKnopf = Stil.hauptKnopf("Abmelden");
        abmeldenKnopf.addActionListener(e -> seiteZeigen(SEITE_LOGIN));
        seite.add(abmeldenKnopf);

        Stil.felderAusrichten(seite);
        return seite;
    }

    // DRY: Beschriftung + Feld + Abstand kam vorher für jedes Feld einzeln vor
    private void feldMitBeschriftung(JPanel seite, String beschriftung, JTextField feld) {
        seite.add(new JLabel(beschriftung));
        seite.add(feld);
        seite.add(Box.createVerticalStrut(ABSTAND_MITTEL));
    }


    // =================================================================
    //  Klick-Aktionen
    // =================================================================

    // läuft bei Klick auf "Anmelden" oder Enter
    private void anmeldenGeklickt() {
        String email = loginEmailFeld.getText();
        String passwort = new String(loginPasswortFeld.getPassword());
        loginPasswortFeld.setText("");   // Passwort nie länger als nötig im Feld lassen

        if (email.isBlank() || passwort.isEmpty()) {
            fehlerAnzeigen(loginMeldung, "Bitte E-Mail und Passwort eingeben.");
            return;
        }
        if (!anmeldeService.istUniEmail(email)) {
            fehlerAnzeigen(loginMeldung, "Nur Hochschul-Adressen (@bht-berlin.de) erlaubt.");
            return;
        }

        Nutzer nutzer = anmeldeService.anmelden(email, passwort);
        if (nutzer == null) {
            // absichtlich allgemein: verrät nicht, ob E-Mail registriert ist
            fehlerAnzeigen(loginMeldung, "E-Mail-Adresse oder Passwort ist falsch.");
            return;
        }

        begruessungText.setText("Hallo " + nutzer.getName() + "!");
        seiteZeigen(SEITE_BEGRUESSUNG);
    }

    // läuft bei Klick auf "Konto anlegen"
    private void registrierenGeklickt() {
        String passwort = new String(regPasswortFeld.getPassword());
        String wiederholung = new String(regPasswortWiederholungFeld.getPassword());

        // Vergleich gehört in die UI: Service bekommt nur EIN Passwort
        if (!passwort.equals(wiederholung)) {
            fehlerAnzeigen(regMeldung, "Die Passwörter stimmen nicht überein.");
            return;
        }

        try {
            anmeldeService.registrieren(regEmailFeld.getText(), regNameFeld.getText(), passwort);
        } catch (IllegalArgumentException e) {
            // Service prüft Regeln & liefert verständliche Meldung -> einfach anzeigen
            fehlerAnzeigen(regMeldung, e.getMessage());
            return;
        }

        String email = regEmailFeld.getText().trim();
        seiteZeigen(SEITE_LOGIN);
        loginEmailFeld.setText(email);   // Nutzer muss E-Mail nicht nochmal tippen
        erfolgAnzeigen(loginMeldung, "Konto angelegt – bitte jetzt anmelden.");
    }


    // =================================================================
    //  Hilfsmethoden
    // =================================================================

    /** wechselt die Seite & räumt alle Eingaben auf, damit keine alten Daten stehen bleiben */
    private void seiteZeigen(String seitenName) {
        allesLeeren();
        seitenWechsler.show(seiten, seitenName);
    }

    private void allesLeeren() {
        for (JTextField feld : new JTextField[]{loginEmailFeld, loginPasswortFeld,
                regNameFeld, regEmailFeld, regPasswortFeld, regPasswortWiederholungFeld}) {
            feld.setText("");
        }
        loginMeldung.setText(" ");
        regMeldung.setText(" ");
    }

    private void fehlerAnzeigen(JLabel zeile, String text) {
        zeile.setForeground(Stil.ROT);
        zeile.setText(text);
    }

    private void erfolgAnzeigen(JLabel zeile, String text) {
        zeile.setForeground(Stil.GRUEN);
        zeile.setText(text);
    }
}
