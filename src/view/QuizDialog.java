package view;

import javax.swing.*;
import java.awt.*;

import model.Frage;

public class QuizDialog extends JDialog {

    // Farben
    Color headerBlau = new Color(219, 232, 251);
    Color orange = new Color(255, 145, 40);
    Color blau = new Color(37, 99, 235);
    Color footerGrau = new Color(247, 248, 250);

    // Teile, die der Controller braucht
    private JLabel fortschritt = new JLabel("Frage 1 von 10");
    private JLabel frage = new JLabel("Hier steht die Frage", SwingConstants.CENTER);
    private JTextField eingabe = new JTextField();
    private JLabel feedback = new JLabel(" ", SwingConstants.CENTER);
    private JButton btnPruefen = new JButton("Antwort prüfen");
    private JButton btnWeiter = new JButton("Nächste Frage");
    private JButton btnBeenden = new JButton("Quiz beenden");

    public QuizDialog(JFrame owner) {
        super(owner, "Quiz-Modus", true);
        setSize(1025, 715);
        setLocationRelativeTo(owner);

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);

        // oben:
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(headerBlau);

        JLabel titel = new JLabel("Rechtschreibtrainer – Quiz");
        titel.setFont(new Font("Arial", Font.BOLD, 24));
        header.add(titel, BorderLayout.WEST);

        fortschritt.setFont(new Font("Arial", Font.PLAIN, 20));
        header.add(fortschritt, BorderLayout.EAST);

        panel.add(header, BorderLayout.NORTH);

        // Mitte:
        JPanel mitte = new JPanel(new GridLayout(4, 1, 10, 10));
        mitte.setBackground(Color.WHITE);

        frage.setFont(new Font("Arial", Font.PLAIN, 24));
        frage.setOpaque(true);
        frage.setBackground(orange);
        mitte.add(frage);

        JLabel antwortText = new JLabel("Antwort:");
        antwortText.setFont(new Font("Arial", Font.PLAIN, 20));
        antwortText.setVerticalAlignment(SwingConstants.BOTTOM);
        mitte.add(antwortText);

        eingabe.setFont(new Font("Arial", Font.PLAIN, 22));
        mitte.add(eingabe);

        feedback.setFont(new Font("Arial", Font.BOLD, 20));
        mitte.add(feedback);

        panel.add(mitte, BorderLayout.CENTER);

        // unten:
        JPanel footer = new JPanel(new BorderLayout());
        footer.setBackground(footerGrau);

        btnPruefen.setBackground(blau);
        btnPruefen.setFont(new Font("Arial", Font.PLAIN, 20));
        footer.add(btnPruefen, BorderLayout.WEST);

        btnWeiter.setBackground(Color.WHITE);
        btnWeiter.setFont(new Font("Arial", Font.PLAIN, 20));
        footer.add(btnWeiter, BorderLayout.CENTER);

        btnBeenden.setBackground(Color.WHITE);
        btnBeenden.setFont(new Font("Arial", Font.PLAIN, 20));
        footer.add(btnBeenden, BorderLayout.EAST);

        panel.add(footer, BorderLayout.SOUTH);

        add(panel);
    }

    /** Zeigt eine neue Frage. Bild ist null bei Textfragen. */
    public void zeigeFrage(Frage f, Image bild) {
        if (bild != null) {
            frage.setText("");
            frage.setIcon(new ImageIcon(skaliere(bild)));
        } else {
            frage.setIcon(null);
            frage.setText(f.getInhalt());
        }
        eingabe.setText("");
        eingabe.setEditable(true);
        feedback.setText(" ");
        btnPruefen.setEnabled(true);
        btnWeiter.setEnabled(false);
    }

    private Image skaliere(Image bild) {
        int b = bild.getWidth(null);
        int h = bild.getHeight(null);
        double faktor = Math.min(1.0, Math.min(400.0 / b, 140.0 / h));
        return bild.getScaledInstance((int) (b * faktor), (int) (h * faktor), Image.SCALE_SMOOTH);
    }

    public void setStatus(int nummer, int anzahl, int punkte) {
        fortschritt.setText("Frage " + nummer + " von " + anzahl + "  |  Punkte: " + punkte);
    }

    public void zeigeErgebnis(boolean richtig, String richtigeAntwort) {
        if (richtig) {
            feedback.setForeground(new Color(0, 130, 0));
            feedback.setText("Richtig!");
        } else {
            feedback.setForeground(Color.RED);
            feedback.setText("Falsch - richtig ist: " + richtigeAntwort);
        }
        eingabe.setEditable(false);
        btnPruefen.setEnabled(false);
        btnWeiter.setEnabled(true);
    }

    public String getAntwort() {
        return eingabe.getText();
    }
    public JTextField getAntwortFeld() {
        return eingabe;
    }
    public JButton getPruefenButton() {
        return btnPruefen;
    }
    public JButton getWeiterButton() {
        return btnWeiter;
    }
    public JButton getBeendenButton() {
        return btnBeenden;
    }
    public static void main(String[] args) {
        new QuizDialog(null).setVisible(true);
    }
}