package de.studybuddy.ui;

import javax.swing.*;
import java.awt.*;

/*
 *  StudyBuddy – Stil.java   (Schicht: ui)
 *  einheitliches Aussehen für alle Fenster: Farben, Schriften, Abstände & Bausteine
 *
 *  Clean Code:
 *   - SRP: Fenster bauen Seiten, Stil weiß, WIE etwas aussieht
 *          (vorher alles in AnmeldeFenster)
 *   - DRY: neue Fenster (z. B. Dokumente) nutzen dieselben Methoden -> sehen gleich aus
 *   - keine Magic Numbers: alle Größen als benannte Konstanten
 *
 *  "final class" + privater Konstruktor: nur Sammlung von Hilfsmethoden, kein Objekt nötig
 */
public final class Stil {

    //  Farben (aus unserem Logo)
    public static final Color BRAUN = new Color(158, 82, 40);
    public static final Color BRAUN_DUNKEL = new Color(74, 44, 24);
    public static final Color ROT = new Color(179, 38, 30);
    public static final Color GRUEN = new Color(46, 125, 50);

    //  Schrift
    private static final String SCHRIFTART = "SansSerif";
    private static final int SCHRIFT_UEBERSCHRIFT = 22;
    private static final int SCHRIFT_KNOPF = 15;

    //  Größen in Pixeln
    private static final int FELD_HOEHE = 40;            // Eingabefelder & Knöpfe gleich hoch
    private static final int RAND_OBEN_UNTEN = 20;
    private static final int RAND_LINKS_RECHTS = 40;

    private Stil() {
        // nicht instanziierbar
    }

    /** leere weiße Seite, Elemente untereinander (BoxLayout Y_AXIS) */
    public static JPanel neueSeite() {
        JPanel seite = new JPanel();
        seite.setLayout(new BoxLayout(seite, BoxLayout.Y_AXIS));
        seite.setBackground(Color.WHITE);
        seite.setBorder(BorderFactory.createEmptyBorder(
                RAND_OBEN_UNTEN, RAND_LINKS_RECHTS, RAND_OBEN_UNTEN, RAND_LINKS_RECHTS));
        return seite;
    }

    /** große, fette Überschrift in Dunkelbraun */
    public static JLabel ueberschrift(String text) {
        return ueberschrift(text, SCHRIFT_UEBERSCHRIFT);
    }

    /** Überschrift mit eigener Schriftgröße (z. B. Begrüßung größer) */
    public static JLabel ueberschrift(String text, int schriftgroesse) {
        JLabel label = new JLabel(text);
        label.setFont(new Font(SCHRIFTART, Font.BOLD, schriftgroesse));
        label.setForeground(BRAUN_DUNKEL);
        return label;
    }

    /** Hauptknopf: braun mit weißer Schrift (z. B. "Anmelden") */
    public static JButton hauptKnopf(String text) {
        JButton knopf = new JButton(text);
        knopf.setBackground(BRAUN);
        knopf.setForeground(Color.WHITE);
        knopf.setFont(new Font(SCHRIFTART, Font.BOLD, SCHRIFT_KNOPF));
        knopf.setOpaque(true);
        knopf.setBorderPainted(false);
        knopf.setFocusPainted(false);
        return knopf;
    }

    /** unauffälliger Knopf, der wie ein Link aussieht (z. B. "Noch kein Konto?") */
    public static JButton linkKnopf(String text) {
        JButton knopf = new JButton(text);
        knopf.setForeground(BRAUN);
        knopf.setContentAreaFilled(false);
        knopf.setBorderPainted(false);
        knopf.setFocusPainted(false);
        knopf.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return knopf;
    }

    /** Zeile für Fehler- oder Erfolgsmeldungen; " " statt "", damit die Zeile Platz behält */
    public static JLabel meldungsZeile() {
        JLabel label = new JLabel(" ");
        label.setForeground(ROT);
        return label;
    }

    /** alles linksbündig; Felder & Hauptknöpfe volle Breite, aber feste Höhe */
    public static void felderAusrichten(JPanel seite) {
        for (Component teil : seite.getComponents()) {
            ((JComponent) teil).setAlignmentX(Component.LEFT_ALIGNMENT);
            if (teil instanceof JTextField || teil instanceof JButton) {
                teil.setMaximumSize(new Dimension(Integer.MAX_VALUE, FELD_HOEHE));
            }
        }
    }

    /**
     * lädt Bild aus Projektordner & verkleinert es ohne Verzerrung
     *
     * @return Bild als JLabel; Text "StudyBuddy", falls Bild fehlt
     *         (Programm soll nicht abstürzen, nur weil Arbeitsverzeichnis falsch ist)
     */
    public static JLabel bild(String pfad, int breite) {
        ImageIcon original = new ImageIcon(pfad);
        if (original.getIconWidth() <= 0) {
            System.out.println("Bild nicht gefunden: " + pfad);
            return new JLabel("StudyBuddy");
        }
        int hoehe = breite * original.getIconHeight() / original.getIconWidth();
        Image klein = original.getImage().getScaledInstance(breite, hoehe, Image.SCALE_SMOOTH);
        return new JLabel(new ImageIcon(klein));
    }
}
