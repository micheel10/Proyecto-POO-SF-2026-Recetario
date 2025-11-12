package GUI;

import javax.swing.JFrame;
import javax.swing.ImageIcon;
import java.awt.Image;

public class VentanaUtil {
    private static final String TITULO = "Album de Estampillas";
    private static final String LOGO_PATH = "src/Imagenes/logoAlbum.png";

    public static void configurarVentana(JFrame frame) {
        frame.setTitle(TITULO);
        try {
            ImageIcon icon = new ImageIcon(LOGO_PATH);
            Image image = icon.getImage();
            frame.setIconImage(image);
        } catch (Exception e) {
            System.err.println("No se pudo cargar el logo: " + e.getMessage());
        }
    }
}
