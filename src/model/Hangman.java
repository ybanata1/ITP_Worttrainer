package model;

public class Hangman {
    public static final int MAX_FEHLER = 6;
    private static final String ALPHABET = "abcdefghijklmnopqrstuvwxyzäöüß";

    private Frage[] fragen;
    private int index = 0;
    private String geraten = "";   // alle bisher geratenen Buchstaben (klein)
    private int fehler = 0;
    private int gewonnen = 0;
    private int verloren = 0;

    public Hangman(Fragenpool pool) {
        fragen = pool.gemischteKopie();
    }

    public boolean istFertig() { return index >= fragen.length; }
    public Frage aktuelleFrage() { return fragen[index]; }
    public int getNummer() { return Math.min(index + 1, fragen.length); }
    public int getAnzahl() { return fragen.length; }
    public int getFehler() { return fehler; }
    public int getGewonnen() { return gewonnen; }
    public int getVerloren() { return verloren; }

    private String wort() { return aktuelleFrage().getAntwort(); }

    private boolean istBuchstabe(String z) { return ALPHABET.indexOf(z.toLowerCase()) >= 0; }
    private boolean istGeraten(String z) { return geraten.indexOf(z.toLowerCase()) >= 0; }

    public boolean istGewonnen() {
        String w = wort();
        for (int i = 0; i < w.length(); i++) {
            String z = w.substring(i, i + 1);
            if (istBuchstabe(z) && !istGeraten(z)) {
                return false;
            }
        }
        return true;
    }

    public boolean istVerloren() { return fehler >= MAX_FEHLER; }
    public boolean istRundeVorbei() { return istGewonnen() || istVerloren(); }

    /** Anzeige des Wortes, z.B. "M a _ c h i n e". Nicht-Buchstaben sind immer sichtbar. */
    public String getAnzeige() {
        String w = wort();
        String anzeige = "";
        for (int i = 0; i < w.length(); i++) {
            String z = w.substring(i, i + 1);
            if (i > 0) {
                anzeige = anzeige + " ";
            }
            if (!istBuchstabe(z) || istGeraten(z)) {
                anzeige = anzeige + z;
            } else {
                anzeige = anzeige + "_";
            }
        }
        return anzeige;
    }

    /** Raet einen Buchstaben. Gibt true zurueck, wenn er im Wort vorkommt. */
    public boolean raten(String buchstabe) {
        if (istRundeVorbei()) {
            return false;
        }
        String z = buchstabe.toLowerCase();
        if (!istBuchstabe(z) || geraten.indexOf(z) >= 0) {
            return false;
        }
        geraten = geraten + z;
        boolean treffer = wort().toLowerCase().indexOf(z) >= 0;
        if (!treffer) {
            fehler++;
        }
        if (istGewonnen()) {
            gewonnen++;
        } else if (istVerloren()) {
            verloren++;
        }
        return treffer;
    }

    /** Naechstes Wort (auch zum Ueberspringen). */
    public void weiter() {
        index++;
        geraten = "";
        fehler = 0;
    }
}