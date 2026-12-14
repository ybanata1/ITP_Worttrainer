package model;

public class Quiz {
    private Frage[] fragen;
    private int index = 0;
    private int richtig = 0;
    private int falsch = 0;

    public Quiz(Fragenpool pool) {
        fragen = pool.gemischteKopie();
    }

    public boolean istFertig() {
        return index >= fragen.length;
    }
    public Frage aktuelleFrage() {
        return fragen[index];
    }
    public int getNummer() {
        return Math.min(index + 1, fragen.length);
    }
    public int getAnzahl() {
        return fragen.length;
    }
    public int getRichtig() {
        return richtig;
    }
    public int getFalsch() {
        return falsch;
    }
    public int getPunkte() {
        return richtig;
    }   // 1 Punkt pro richtiger Antwort

    /**
     * Vergleicht die Antwort (Gross-/Kleinschreibung zaehlt, da Rechtschreibung).
     */
    public boolean pruefen(String eingabe) {
        boolean ok = aktuelleFrage().getAntwort().equals(eingabe);
        if (ok) {
            richtig++;
        } else {
            falsch++;
        }
        return ok;
    }

    /** Nächste Frage (auch zum Überspringen, zaehlt dann nicht in der Statistik).
     */
    public void weiter() { index++; }
}