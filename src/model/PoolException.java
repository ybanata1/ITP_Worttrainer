package model;

/** Fehler beim Laden oder Speichern des Fragenpools. */
public class PoolException extends Exception {
    public PoolException(String meldung) {
        super(meldung);
    }
}
