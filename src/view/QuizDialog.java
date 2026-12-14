package view;

import javax.swing.*;
import java.awt.*;

public class QuizDialog extends JDialog {

    // Farben
    Color headerBlau = new Color(219, 232, 251);
    Color orange = new Color(255, 145, 40);
    Color blau = new Color(37, 99, 235);
    Color footerGrau = new Color(247, 248, 250);


    public QuizDialog(JFrame owner) {
        super(owner, "Quiz-Modus", true);
        setSize(1025, 715);
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(owner);

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);

        // oben:
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(headerBlau);

        JLabel titel = new JLabel("Rechtschreibtrainer – Quiz");
        titel.setFont(new Font("Arial", Font.BOLD, 24));
        header.add(titel, BorderLayout.WEST);

        JLabel fortschritt = new JLabel("Frage 1 von 10");
        fortschritt.setFont(new Font("Arial", Font.PLAIN, 20));
        header.add(fortschritt, BorderLayout.EAST);

        panel.add(header, BorderLayout.NORTH);

        // Mitte:
        JPanel mitte = new JPanel(new GridLayout(3, 1, 10, 10));
        mitte.setBackground(Color.WHITE);

        JLabel frage = new JLabel("Hier steht die Frage", SwingConstants.CENTER);
        frage.setFont(new Font("Arial", Font.PLAIN, 24));
        frage.setOpaque(true);
        frage.setBackground(orange);
        mitte.add(frage);

        JLabel antwortText = new JLabel("Antwort:");
        antwortText.setFont(new Font("Arial", Font.PLAIN, 20));
        antwortText.setVerticalAlignment(SwingConstants.BOTTOM);
        mitte.add(antwortText);

        JTextField eingabe = new JTextField();
        eingabe.setFont(new Font("Arial", Font.PLAIN, 22));
        mitte.add(eingabe);

        panel.add(mitte, BorderLayout.CENTER);

        // unten:
        JPanel footer = new JPanel(new BorderLayout());
        footer.setBackground(footerGrau);


        JButton btnPruefen = new JButton("Antwort prüfen");
        btnPruefen.setBackground(blau);
        btnPruefen.setFont(new Font("Arial", Font.PLAIN, 20));
        footer.add(btnPruefen, BorderLayout.WEST);

        JButton btnBeenden = new JButton("Quiz beenden");
        btnBeenden.setBackground(Color.WHITE);
        btnBeenden.setFont(new Font("Arial", Font.PLAIN, 20));
        btnBeenden.addActionListener(e -> dispose());
        footer.add(btnBeenden, BorderLayout.EAST);

        panel.add(footer, BorderLayout.SOUTH);

        add(panel);
    }

    public static void main(String[] args) {
        new QuizDialog(null).setVisible(true);
    }
}