package model;

import java.awt.Image;
import java.net.URL;
import java.net.URLConnection;

import javax.imageio.ImageIO;

public class BildLader {
    /**
     *  Lödt ein Bild von einer URL (max. 5 Sekunden).
     *  Gibt null züruck, wenn es nicht klappt.
     */
    public static Image laden(String url) {
        try {
            URLConnection verbindung = new URL(url).openConnection();
            verbindung.setConnectTimeout(5000);
            verbindung.setReadTimeout(5000);
            return ImageIO.read(verbindung.getInputStream());
        } catch (Exception e) {
            return null;
        }
    }
}