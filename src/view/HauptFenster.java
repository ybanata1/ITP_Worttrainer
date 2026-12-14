package view;

import javax.swing.*;
import java.awt.*;

public class HauptFenster extends JFrame {

    // Farben
    Color headerBlau = new Color(219, 232, 251);
    Color orange = new Color(255, 145, 40);
    Color blau = new Color(37, 99, 235);
    Color footerGrau = new Color(247, 248, 250);
    Color randGrau = new Color(210, 214, 220);
    Color textDunkel = new Color(40, 44, 52);

    public HauptFenster() {
        setTitle("Rechtschreibtrainer");
        setSize(1025, 715);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);

        // oben:
        JLabel titel = new JLabel("Rechtschreibtrainer", SwingConstants.CENTER);
        titel.setFont(new Font("Arial", Font.BOLD, 24));
        titel.setOpaque(true);
        titel.setBackground(headerBlau);
        panel.add(titel, BorderLayout.NORTH);

        // Mitte:
        JPanel mitte = new JPanel(new BorderLayout(10, 10));
        mitte.setBackground(Color.WHITE);

        JLabel frage = new JLabel("Was möchtest du machen?", SwingConstants.CENTER);
        frage.setFont(new Font("Arial", Font.PLAIN, 24));
        frage.setOpaque(true);
        frage.setBackground(orange);
        mitte.add(frage, BorderLayout.NORTH);

        JPanel buttons = new JPanel(new GridLayout(2, 2, 10, 10));
        buttons.setBackground(Color.WHITE);

        JButton btnHinzufuegen = new JButton("Liste hinzufügen");
        JButton btnHangman = new JButton("Hangman");
        JButton btnQuiz = new JButton("Quiz-Modus");
        JButton btnVerwalten = new JButton("Listen verwalten");

        btnHinzufuegen.setBackground(blau);
        btnHangman.setBackground(blau);
        btnQuiz.setBackground(blau);
        btnVerwalten.setBackground(blau);

        btnHinzufuegen.setForeground(Color.WHITE);
        btnHangman.setForeground(Color.WHITE);
        btnQuiz.setForeground(Color.WHITE);
        btnVerwalten.setForeground(Color.WHITE);

        btnHinzufuegen.setFont(new Font("Arial", Font.PLAIN, 20));
        btnHangman.setFont(new Font("Arial", Font.PLAIN, 20));
        btnQuiz.setFont(new Font("Arial", Font.PLAIN, 20));
        btnVerwalten.setFont(new Font("Arial", Font.PLAIN, 20));

        buttons.add(btnHinzufuegen);
        buttons.add(btnHangman);
        buttons.add(btnQuiz);
        buttons.add(btnVerwalten);

        mitte.add(buttons, BorderLayout.CENTER);
        panel.add(mitte, BorderLayout.CENTER);

        // unten:
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.RIGHT, 50, 20));
        footer.setBackground(footerGrau);

        JButton btnBeenden = new JButton("Beenden");
        btnBeenden.setBackground(Color.WHITE);
        btnBeenden.setForeground(textDunkel);
        btnBeenden.setFont(new Font("Arial", Font.PLAIN, 20));
        footer.add(btnBeenden);

        panel.add(footer, BorderLayout.SOUTH);

        add(panel);
    }

    public static void main(String[] args) {
        new HauptFenster().setVisible(true);
    }
}