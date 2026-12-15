/*
 *  StudyBuddy – AnmeldeFenster.java   (Schicht: ui)
 *  Fenster: sieht der Nutzer
 *  gebaut mit "Swing" (Oberflächen-Bibliothek(in Java schon eingebaut)
 *
 *  Fenster 2 "Seiten", zwischen denen wir umschalten:
 *    Seite "login"       -> E-Mail, Passwort, Knopf "Anmelden"
 *    Seite "begruessung" -> Teddybär winkt & sagt Hallo (F02)
 *
 *  wichtige Begriffe:
 *    JFrame     = Fenster selbst
 *    JPanel     = eine Fläche, auf die man Elemente legt
 *    JLabel     = ein Text oder Bild
 *    JTextField = ein Eingabefeld
 *    JPasswordField = Eingabefeld, das Punkte statt Buchstaben zeigt
 *    JButton    = ein Knopf
 *
 *  Architektur: Fenster spricht NUR mit AnmeldeService, nie direkt mit Repository (3-Schichten-Regel: ui -> service -> repository)
 */

package de.studybuddy.ui;

import de.studybuddy.domain.Nutzer;
import de.studybuddy.service.AnmeldeService;

import javax.swing.*;   // alle Swing-Bausteine (JFrame, JButton, ...)
import java.awt.*;      // Farben, Schriften, Layouts

// "extends JFrame": Klasse ist ein Fenster & erbt alles, was ein normales Fenster kann (Titel, Größe, sichtbar machen, ...)
public class AnmeldeFenster extends JFrame {

    // -----------------------------------------------------------------
    //  Farben (aus unserem Logo)
    // -----------------------------------------------------------------
    private final Color BRAUN = new Color(158, 82, 40);
    private final Color BRAUN_DUNKEL = new Color(74, 44, 24);
    private final Color ROT = new Color(179, 38, 30);

    // -----------------------------------------------------------------
    //  Bestandteile, auf die wir später noch zugreifen müssen (deshalb hier oben als "Attribute" & nicht nur lokal)
    // -----------------------------------------------------------------
    private final AnmeldeService anmeldeService;         // Prüf-Logik aus Service-Schicht
    private JTextField emailFeld = new JTextField();
    private JPasswordField passwortFeld = new JPasswordField();
    private JLabel fehlerText = new JLabel(" ");          // " " statt "", damit Zeile Platz behält
    private JLabel begruessungText = new JLabel("Hallo!");

    // Umschalten zwischen 2 Seiten
    private CardLayout seitenWechsler = new CardLayout();
    private JPanel seiten = new JPanel(seitenWechsler);


    //  Konstruktor: einmal aufgerufen, wenn Fenster erzeugt wird
    public AnmeldeFenster(AnmeldeService anmeldeService) {
        this.anmeldeService = anmeldeService;

        // Grundeinstellungen Fenster
        setTitle("StudyBuddy – Anmelden");
        setSize(420, 600);                         // Breite, Höhe in Pixeln
        setLocationRelativeTo(null);               // in Bildschirmmitte öffnen
        setDefaultCloseOperation(EXIT_ON_CLOSE);   // Programm beenden, wenn man Fenster schließt

        // beide Seiten bauen & Seitenwechsler geben
        seiten.add(loginSeiteBauen(), "login");
        seiten.add(begruessungsSeiteBauen(), "begruessung");
        add(seiten);

        // Enter-Taste: wie Klick auf "Anmelden"
        getRootPane().setDefaultButton(anmeldenKnopf);
    }


    //  1. Seite: Anmeldeformular

    // Knopf auch im Konstruktor (für Enter-Taste)
    private JButton anmeldenKnopf = new JButton("Anmelden");

    private JPanel loginSeiteBauen() {
        JPanel seite = neueSeite();

        // Logo oben (Bild aus unserem Ordner)
        seite.add(bildLaden("StudyBuddy_Bilder/Logo.png", 220));

        // Überschrift
        JLabel titel = new JLabel("Willkommen zurück!");
        titel.setFont(new Font("SansSerif", Font.BOLD, 22));
        titel.setForeground(BRAUN_DUNKEL);
        seite.add(titel);
        seite.add(Box.createVerticalStrut(20));    // 20 Pixel Abstand

        // E-Mail: Beschriftung + Feld
        seite.add(new JLabel("Hochschul-E-Mail (@bht-berlin.de)"));
        seite.add(emailFeld);
        seite.add(Box.createVerticalStrut(12));

        // Passwort: Beschriftung + Feld
        seite.add(new JLabel("Passwort"));
        seite.add(passwortFeld);
        seite.add(Box.createVerticalStrut(20));

        // Knopf "Anmelden"
        knopfGestalten(anmeldenKnopf);
        // Klick -> Methode anmeldenGeklickt() aufrufen
        // "e -> ..." ist eine Kurzschreibweise (Lambda) für "wenn geklickt, dann ..."
        anmeldenKnopf.addActionListener(e -> anmeldenGeklickt());
        seite.add(anmeldenKnopf);
        seite.add(Box.createVerticalStrut(10));

        // Platz für Fehlermeldungen (anfangs leer)
        fehlerText.setForeground(ROT);
        seite.add(fehlerText);

        // alle Felder gleich breit machen & linksbündig ausrichten -> sieht besser aus
        felderAusrichten(seite);
        return seite;
    }


    // 2. Seite: Begrüßung durch Teddybären (F02)
    // Seite sieht man nach erfolgreicher Anmeldung
    private JPanel begruessungsSeiteBauen() {
        JPanel seite = neueSeite();

        //etwas Platz nach oben lassen -> sieht besser aus
        seite.add(Box.createVerticalStrut(30));
        //Bild vom winkenden Teddy (aus Ordner)
        seite.add(bildLaden("StudyBuddy_Bilder/Hello.png", 180));
        //Platz zwischen Bild & Text -> sieht besser aus
        seite.add(Box.createVerticalStrut(16));

        //Text groß & fett in dunkelbraun
        //Name erst bei Anmeldung eingesetzt
        begruessungText.setFont(new Font("SansSerif", Font.BOLD, 24));
        begruessungText.setForeground(BRAUN_DUNKEL);
        seite.add(begruessungText);

        //weiterer Willkommenssatz
        seite.add(new JLabel("Schön, dass du da bist. Lass uns gemeinsam lernen!"));

        //Platz lassen vor Abmelden Knopf
        seite.add(Box.createVerticalStrut(24));

        // Knopf "Abmelden" (in passender Farbe) erstellen
        JButton abmeldenKnopf = new JButton("Abmelden");
        knopfGestalten(abmeldenKnopf);

        //Aktionen, nachdem "Abmelden" geklickt wurde
        abmeldenKnopf.addActionListener(e -> {
            emailFeld.setText(""); // E-Mail-Feld leeren
            passwortFeld.setText(""); //Passwort-Feld leeren
            fehlerText.setText(" "); //mögliche alte Fehlermeldung entfernen
            seitenWechsler.show(seiten, "login"); // zur Anmeldeseite zurück wechseln
        });
        //Knopf auf Seite ablegen
        seite.add(abmeldenKnopf);

        //gut ausrichten alles
        felderAusrichten(seite);

        //fertige Seite
        return seite;
    }


    // Klick auf "Anmelden"
    // Methode läuft immer, wenn "Anmelden" geklickt wird/Enter gedrückt wird
    private void anmeldenGeklickt() {

        // 1. Eingaben aus Feldern holen
        String email = emailFeld.getText();
        String passwort = new String(passwortFeld.getPassword());

        // 2. Ist ein Feld leer?
        if (email.isBlank() || passwort.isEmpty()) {
            fehlerText.setText("Bitte E-Mail und Passwort eingeben.");
            return;   // beendet Methode –> Rest übersprungen
        }

        // 3. Ist es eine Hochschul-Adresse? (F01)
        // (hier: wenn keine, dann...)
        if (!anmeldeService.istUniEmail(email)) {
            fehlerText.setText("Nur Hochschul-Adressen (@bht-berlin.de) erlaubt.");
            return;
        }

        // 4. Passen E-Mail & Passwort?
        Nutzer nutzer = anmeldeService.anmelden(email, passwort);
        passwortFeld.setText("");   // Passwort-Feld immer geleert, egal ob richtig/ falsch

        //wenn kein Nutzer zurückkommt, dann etwas falsch
        if (nutzer == null) {
            // absichtlich allgemein: nicht verraten, ob E-Mail existiert/ nur  Passwort falsch -> verhindert herausfinden, welche Adressen registriert
            fehlerText.setText("E-Mail-Adresse oder Passwort ist falsch.");
            return;
        }

        // 5. alles richtig -> Begrüßung anzeigen (F02)
        begruessungText.setText("Hallo " + nutzer.getName() + "!");
        seitenWechsler.show(seiten, "begruessung");
    }



    //  Hilfsmethoden:für Aufgaben, die mehrmals vorkommen

    //leere Seite erstellen
    //für beide Seiten
    private JPanel neueSeite() {
        //neue leere Fläche
        JPanel seite = new JPanel();
        // BoxLayout Y_AXIS -> alles, was man hinzufügt -> untereinander
        seite.setLayout(new BoxLayout(seite, BoxLayout.Y_AXIS));
        //Hintergrund: weiß
        seite.setBackground(Color.WHITE);
        // Innenabstand: oben, links, unten, rechts
        seite.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));
        //fertige Seite zurück
        return seite;
    }

    //Knopf in gewünschten Farben gestalten
    //für "Anmelden" & "Abmelden"
    private void knopfGestalten(JButton knopf) {
        knopf.setBackground(BRAUN); //Hintergrund: braun
        knopf.setForeground(Color.WHITE); //Schrift: weiß
        knopf.setFont(new Font("SansSerif", Font.BOLD, 15)); //Schrift
        knopf.setOpaque(true);
        knopf.setBorderPainted(false);
        knopf.setFocusPainted(false);
    }

  // Elemente ausrichten (linksbündig)
    private void felderAusrichten(JPanel seite) {
        //jedes Element durchgehen
        for (Component teil : seite.getComponents()) {
            //linksbündig ausrichten
            ((JComponent) teil).setAlignmentX(Component.LEFT_ALIGNMENT);
            //Eingabefeld/ Knopf? -> so breit wie möglich (aber nur 40 Pixel hoch)
            if (teil instanceof JTextField || teil instanceof JButton) {
                // volle Breite, aber feste Höhe von 40 Pixeln
                teil.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
            }
        }
    }

  // Bild laden
    // holt Bild aus Ordner & macht es kleiner
    private JLabel bildLaden(String pfad, int breite) {
        // Bild (aus Datei) laden
        ImageIcon original = new ImageIcon(pfad);

        // Bild nicht gefunden - Breite 0/ kleiner
        if (original.getIconWidth() <= 0) {
            System.out.println("Bild nicht gefunden: " + pfad); //Hinweis
            return new JLabel("StudyBuddy"); //stattdessen Text
        }

        // verkleinern (Höhe passend zur Breite, damit es nicht verzerrt wird)
        int hoehe = breite * original.getIconHeight() / original.getIconWidth();
        Image klein = original.getImage().getScaledInstance(breite, hoehe, Image.SCALE_SMOOTH);
        //verkleinertes Bild zurück
        return new JLabel(new ImageIcon(klein));
    }
}
