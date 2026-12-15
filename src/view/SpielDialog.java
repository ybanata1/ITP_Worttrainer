package view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SpielDialog extends JDialog {

    public SpielDialog(JFrame owner) {
        super(owner, "Hangman", true);

        setSize(1025, 715);
        setLocationRelativeTo(owner);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        // Farben
        Color headerBlau = new Color(219, 232, 251);
        Color orange = new Color(255, 145, 40);
        Color blau = new Color(37, 99, 235);
        Color footerGrau = new Color(247, 248, 250);

        // Schrift
        Font schrift = new Font("Arial", Font.PLAIN, 20);

        // Oben
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(headerBlau);

        JLabel titel = new JLabel("Rechtschreibtrainer – Hangman");
        titel.setFont(new Font("Arial", Font.BOLD, 24));

        JLabel fehlerText = new JLabel("Fehler: 0 von 10");
        fehlerText.setFont(schrift);

        header.add(titel, BorderLayout.WEST);
        header.add(fehlerText, BorderLayout.EAST);

        add(header, BorderLayout.NORTH);

        // Mitte
        JPanel mitte = new JPanel(new GridLayout(1, 2, 30, 0));
        mitte.setBackground(Color.WHITE);

        HangmanPanel hangmanPanel = new HangmanPanel();
        mitte.add(hangmanPanel);

        // Rechte Seite
        JPanel rechts = new JPanel(new GridLayout(4, 1, 10, 10));
        rechts.setBackground(Color.WHITE);

        JLabel wort = new JLabel("_ _ _ _ _ _", JLabel.CENTER);
        wort.setFont(new Font("Arial", Font.BOLD, 32));
        wort.setOpaque(true);
        wort.setBackground(orange);

        JLabel buchstabeText = new JLabel("Buchstabe:");
        buchstabeText.setFont(schrift);
        buchstabeText.setVerticalAlignment(JLabel.BOTTOM);

        JTextField eingabe = new JTextField();
        eingabe.setFont(new Font("Arial", Font.PLAIN, 22));

        JButton btnRaten = new JButton("Raten");
        btnRaten.setBackground(blau);
        btnRaten.setFont(schrift);

        rechts.add(wort);
        rechts.add(buchstabeText);
        rechts.add(eingabe);
        rechts.add(btnRaten);

        mitte.add(rechts);
        add(mitte, BorderLayout.CENTER);

        // Unten
        JPanel footer = new JPanel(new BorderLayout());
        footer.setBackground(footerGrau);

        JButton btnBeenden = new JButton("Spiel beenden");
        btnBeenden.setBackground(Color.WHITE);
        btnBeenden.setFont(schrift);

        btnBeenden.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });

        footer.add(btnBeenden, BorderLayout.EAST);
        add(footer, BorderLayout.SOUTH);
    }

    public static void main(String[] args) {
        SpielDialog dialog = new SpielDialog(null);
        dialog.setVisible(true);
    }
}