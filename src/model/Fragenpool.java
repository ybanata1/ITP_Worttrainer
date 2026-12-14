package model;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Random;

/**
 * Der Fragenpool. Textformat: eine Frage pro Zeile TYP|Frage|Antwort
 * Leere Zeilen und Zeilen mit # am Anfang werden ignoriert.
 */
public class Fragenpool {
    private static final int MAX = 1000;
    private Frage[] fragen = new Frage[MAX];
    private int anzahl = 0;

    public int size() {
        return anzahl;
    }
    public boolean isEmpty(){
        return anzahl == 0;
    }
    public Frage getFrage(int index){
        return fragen[index];
    }
    public void hinzufuegen(Frage f){
        if(anzahl < MAX){
            fragen[anzahl] = f;
            anzahl++;
        }
    }
    public void ersetzen(int index, Frage f){
        fragen[index] = f;
    }
    public void loeschen(int index){
        for(int i = index; i < anzahl -1; i++){
            fragen[i] = fragen[i+1];
        }
        anzahl--;
        fragen[anzahl] = null;
    }
    /** Kopie aller Fragen in zufälliger Reihenfolge (für Quiz und Spiel) */
    public Frage[] gemischteKopie(){
        Frage[] kopie = new Frage[anzahl];
        for(int i = 0; i < anzahl; i++){
            kopie[i] = fragen[i];
        }
        Random r = new Random();
        for(int i = 0; i < anzahl -1; i--){
            int j = r.nextInt(i + 1);
            Frage f = kopie[i];
            kopie[i] = kopie[j];
            kopie[j] = f;
        }
        return kopie;
    }
    /**
     * Lädt den Pool aus einer Datei.
     * Gibt null zurueck, wenn alles passt, sonst den Fehlertext.
     * Bei einem Fehler bleibt der alte Pool unveraendert.
     */
    public String laden(File datei) {
        Frage[] neu = new Frage[MAX];
        int n = 0;
        try(FileReader in = new FileReader(datei)){
            String text = "";
            int z = in.read();
            while(z!=-1){
                text += (char) z;
                z = in.read();
            }
            in.close();
            text = text.replace("\r", "");
            // Text für eine Zeile durchgehen
            int start = 0;
            int nr = 0;
            while(start < text.length()) {
                int ende = text.indexOf("\n", start);
                if(ende < 0){
                    ende = text.length();
                }
                String zeile = text.substring(start, ende);
                start = ende + 1;
                nr++;
                if(!zeile.equals("") && zeile.indexOf("#") != 0) {
                    // Positionen der drei | suchen: TYP|Frage|Antwort
                    int p1 = zeile.indexOf("|");
                    int p2 = zeile.indexOf("|", p1 +1);
                    int p3 = zeile.indexOf("|", p2 + 1);
                    if(p1 < 0 || p2 < 0 || p3 >= 0) {
                        return "Fehler in Zeile " +nr+": erwartet TYP|Frage|Antwort";
                    }
                    String typText = zeile.substring(0, p1);
                    String frage = zeile.substring(p1 + 1, p2);
                    String antwort = zeile.substring(p2 + 1);
                    if(frage.equals("") || antwort.equals("")){
                        return "Fehler in Zeile "+nr+": Frage oder Antwort ist leer";
                    }
                    int typ = 0;
                    if(typText.equals("TEXT")){
                        typ = Frage.TEXT;
                    } else if(typText.equals("BILD")){
                        typ = Frage.BILD;
                    } else{
                        return "Fehler in Zeile "+nr+": Typ muss TEXT oder BILD sein";
                    }
                    if(n >= MAX) {
                        return "Zu viele Fragen (max. "+MAX+")";
                    }
                    neu[n] = new Frage(typ,frage,antwort);
                    n++;
                }
            }
        } catch (IOException e) {
            return "Datei konnte nicht gelesen werden.";
        }
        fragen = neu;
        anzahl = n;
        return null;
    }
    /** Speichert den Pool. Gibt null zurueck wenn es geklappt hat, sonst den Fehlertext. */
    public String speichern(File datei) {
        try(PrintWriter out = new PrintWriter(datei)) {
            for (int i = 0; i < anzahl; i++) {
                out.println(fragen[i].getTypName() + "|" + fragen[i].getInhalt() + "|" + fragen[i].getAntwort());
            }
        } catch (IOException e) {
            return "Datei konnte nicht gespeichert werden.";
        }
        return null;
    }
}