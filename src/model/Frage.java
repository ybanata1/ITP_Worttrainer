package model;

public class Frage {
    public static final int TEXT = 1; // Fragetyp 1: Frage ist ein Text
    public static final int BILD = 2; // Fragetyp 2: Frage ist die URL eines Bildes

    private int typ;
    private String inhalt; // Text oder Bild-URL
    private String antwort; // richtige Antwort (immer Text)

    public Frage(int typ, String inhalt, String antwort) {
        this.typ = typ;
        this.inhalt = inhalt;
        this.antwort = antwort;
    }

    public int getTyp() { return typ; }
    public String getInhalt() { return inhalt; }
    public String getAntwort() { return antwort; }

    public String getTypName() {
        if (typ == BILD) {
            return "BILD";
        }
        return "TEXT";
    }

    public String toString() {
        return "[" + getTypName() + "] " + inhalt + "  =  " + antwort;
    }
}