package view;

import javax.swing.*;
import java.awt.*;

public class HangmanPanel extends JPanel {

    int fehler = 0;

    public HangmanPanel() {
        setBackground(Color.WHITE);
    }

    public void setFehler(int fehler) {
        this.fehler = fehler;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(Color.BLACK);

        if (fehler >= 1)  g.drawLine(40, 380, 260, 380);    // Boden
        if (fehler >= 2)  g.drawLine(90, 380, 90, 40);      // Pfosten
        if (fehler >= 3)  g.drawLine(90, 40, 230, 40);      // Balken oben
        if (fehler >= 4)  g.drawLine(230, 40, 230, 90);     // Seil
        if (fehler >= 5)  g.drawOval(205, 90, 50, 50);      // Kopf
        if (fehler >= 6)  g.drawLine(230, 140, 230, 250);   // Körper
        if (fehler >= 7)  g.drawLine(230, 165, 190, 215);   // linker Arm
        if (fehler >= 8)  g.drawLine(230, 165, 270, 215);   // rechter Arm
        if (fehler >= 9)  g.drawLine(230, 250, 195, 320);   // linkes Bein
        if (fehler >= 10) g.drawLine(230, 250, 265, 320);   // rechtes Bein
    }

    // Nur zum Anschauen
    public static void main(String[] args) {
        JFrame f = new JFrame("Vorschau: HangmanPanel");
        f.setSize(400, 500);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLocationRelativeTo(null);

        HangmanPanel hp = new HangmanPanel();
        hp.setFehler(10);
        f.add(hp);

        f.setVisible(true);
    }
}