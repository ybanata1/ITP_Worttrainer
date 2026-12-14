package view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

import model.Frage;
import model.Fragenpool;

public class Verwaltungsdialog extends JDialog implements ActionListener {

    private JPanel fragenPanel;
    private JButton[] fragenButtons;
    private JCheckBox bildBox;

    private JTextField inhaltFeld;
    private JTextField antwortFeld;

    private JButton btnLaden;
    private JButton btnSpeichern;
    private JButton btnHinzufuegen;
    private JButton btnAendern;
    private JButton btnLoeschen;
    private JButton btnSchliessen;

    private int auswahl = -1;
    private Fragenpool pool;

    public Verwaltungsdialog(JFrame owner) {
        super(owner, "Listen verwalten", true);

        setSize(1025, 715);
        setLocationRelativeTo(owner);
        setLayout(new BorderLayout());

        // Farben und Schrift
        Color hellblau = new Color(219, 232, 251);
        Color blau = new Color(37, 99, 235);
        Color grau = new Color(247, 248, 250);

        Font schrift = new Font("Arial", Font.PLAIN, 20);

        // Überschrift
        JPanel oben = new JPanel(new BorderLayout());
        oben.setBackground(hellblau);

        JLabel titel = new JLabel("Rechtschreibtrainer – Listen verwalten");
        titel.setFont(new Font("Arial", Font.BOLD, 24));

        oben.add(titel, BorderLayout.WEST);
        add(oben, BorderLayout.NORTH);

        // Mitte
        JPanel mitte = new JPanel(new BorderLayout(30, 10));
        mitte.setBackground(Color.WHITE);

        // Fragen anzeigen
        fragenPanel = new JPanel(new GridLayout(0, 1));
        fragenPanel.setBackground(Color.WHITE);

        JScrollPane scroll = new JScrollPane(fragenPanel);
        mitte.add(scroll, BorderLayout.CENTER);

        // Buttons erstellen
        btnLaden = new JButton("Datei laden");
        btnSpeichern = new JButton("Datei speichern");
        btnHinzufuegen = new JButton("Hinzufügen");
        btnAendern = new JButton("Ändern");
        btnLoeschen = new JButton("Löschen");

        JPanel rechts = new JPanel(new GridLayout(5, 1, 10, 10));
        rechts.setBackground(Color.WHITE);

        btnLaden.setBackground(blau);
        btnSpeichern.setBackground(blau);
        btnHinzufuegen.setBackground(blau);
        btnAendern.setBackground(blau);
        btnLoeschen.setBackground(blau);

        btnLaden.setFont(schrift);
        btnSpeichern.setFont(schrift);
        btnHinzufuegen.setFont(schrift);
        btnAendern.setFont(schrift);
        btnLoeschen.setFont(schrift);

        rechts.add(btnLaden);
        rechts.add(btnSpeichern);
        rechts.add(btnHinzufuegen);
        rechts.add(btnAendern);
        rechts.add(btnLoeschen);

        mitte.add(rechts, BorderLayout.EAST);

        // Eingabefelder
        JPanel eingabe = new JPanel(new GridLayout(3, 2, 10, 10));
        eingabe.setBackground(Color.WHITE);

        JLabel typText = new JLabel("Fragetyp:");
        JLabel inhaltText = new JLabel("Frage / Bild-URL:");
        JLabel antwortText = new JLabel("Richtige Antwort:");

        typText.setFont(schrift);
        inhaltText.setFont(schrift);
        antwortText.setFont(schrift);

        bildBox = new JCheckBox("Bildfrage");
        bildBox.setBackground(Color.WHITE);
        bildBox.setFont(schrift);

        inhaltFeld = new JTextField();
        antwortFeld = new JTextField();

        inhaltFeld.setFont(schrift);
        antwortFeld.setFont(schrift);

        eingabe.add(typText);
        eingabe.add(bildBox);
        eingabe.add(inhaltText);
        eingabe.add(inhaltFeld);
        eingabe.add(antwortText);
        eingabe.add(antwortFeld);

        mitte.add(eingabe, BorderLayout.SOUTH);
        add(mitte, BorderLayout.CENTER);

        // Schließen-Button
        JPanel unten = new JPanel(new BorderLayout());
        unten.setBackground(grau);

        btnSchliessen = new JButton("Schließen");
        btnSchliessen.setBackground(Color.WHITE);
        btnSchliessen.setFont(schrift);

        unten.add(btnSchliessen, BorderLayout.EAST);
        add(unten, BorderLayout.SOUTH);
    }

    // Fragen anzeigen
    public void setFragen(Fragenpool pool) {
        this.pool = pool;

        fragenPanel.removeAll();
        auswahl = -1;

        fragenButtons = new JButton[pool.size()];

        for (int i = 0; i < pool.size(); i++) {

            Frage frage = pool.getFrage(i);

            fragenButtons[i] = new JButton(frage.toString());
            fragenButtons[i].setBackground(Color.WHITE);
            fragenButtons[i].setFont(new Font("Arial", Font.PLAIN, 20));
            fragenButtons[i].addActionListener(this);

            fragenPanel.add(fragenButtons[i]);
        }

        fragenPanel.revalidate();
        fragenPanel.repaint();
    }

    // Frage auswählen
    public void actionPerformed(ActionEvent e) {

        for (int i = 0; i < fragenButtons.length; i++) {

            if (e.getSource() == fragenButtons[i]) {
                auswahl = i;
                setEingabe(pool.getFrage(i));
                fragenButtons[i].setBackground(Color.LIGHT_GRAY);
            } else {
                fragenButtons[i].setBackground(Color.WHITE);
            }
        }
    }

    // Eingabefelder ausfüllen
    public void setEingabe(Frage f) {

        if (f.getTyp() == 2) {
            bildBox.setSelected(true);
        } else {
            bildBox.setSelected(false);
        }

        inhaltFeld.setText(f.getInhalt());
        antwortFeld.setText(f.getAntwort());
    }

    // Eingabefelder leeren
    public void leereEingabe() {
        inhaltFeld.setText("");
        antwortFeld.setText("");
        bildBox.setSelected(false);
    }

    // Getter
    public int getAuswahl() {
        return auswahl;
    }

    public int getTyp() {

        if (bildBox.isSelected()) {
            return 2;
        } else {
            return 1;
        }
    }

    public String getInhalt() {
        return inhaltFeld.getText();
    }

    public String getAntwort() {
        return antwortFeld.getText();
    }

    public JButton getLadenButton() {
        return btnLaden;
    }

    public JButton getSpeichernButton() {
        return btnSpeichern;
    }

    public JButton getHinzufuegenButton() {
        return btnHinzufuegen;
    }

    public JButton getAendernButton() {
        return btnAendern;
    }

    public JButton getLoeschenButton() {
        return btnLoeschen;
    }

    public JButton getSchliessenButton() {
        return btnSchliessen;
    }
}