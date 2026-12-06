package GUI;

import java.awt.AlphaComposite;
import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.net.URL;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class VentanaUtil {
    private static final String TITULO = "Recetario";
    private static final String LOGO = "/Imagenes/logoRecetario.png";

    /** Título y logo de la ventana. */
    public static void configurarVentana(JFrame frame) {
        frame.setTitle(TITULO);
        Image logo = cargarImagen(LOGO);
        if (logo != null) {
            frame.setIconImage(logo);
        }
    }

    /** Lee una imagen de /Imagenes (dentro del programa). Devuelve null si no existe. */
    public static Image cargarImagen(String ruta) {
        URL url = VentanaUtil.class.getResource(ruta);
        return (url == null) ? null : new ImageIcon(url).getImage();
    }

    /** Panel con imagen de fondo translúcida (0.0 = invisible, 1.0 = totalmente opaca). */
    public static JPanel crearPanelConFondo(String ruta, float transparencia) {
        final Image fondo = cargarImagen(ruta);
        JPanel panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                if (fondo != null) {
                    Graphics2D g2 = (Graphics2D) g.create();
                    g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, transparencia));
                    g2.drawImage(fondo, 0, 0, getWidth(), getHeight(), this);
                    g2.dispose();
                }
            }
        };
        panel.setLayout(null);
        return panel;
    }

    /** Ícono que LLENA w x h recortando lo que sobre sin deformar la foto. */
    public static ImageIcon icono(BufferedImage origen, int w, int h) {
        double escala = Math.max((double) w / origen.getWidth(), (double) h / origen.getHeight());
        int nuevoAncho = (int) Math.ceil(origen.getWidth() * escala);
        int nuevoAlto = (int) Math.ceil(origen.getHeight() * escala);
        BufferedImage salida = new BufferedImage(w, h, BufferedImage.TYPE_INT_RGB);
        Graphics2D g = salida.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
        g.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
        g.drawImage(origen, (w - nuevoAncho) / 2, (h - nuevoAlto) / 2, nuevoAncho, nuevoAlto, null);
        g.dispose();
        return new ImageIcon(salida);
    }

    /** Ícono de un recurso de /Imagenes que CABE completo en maxW x maxH. */
    public static ImageIcon iconoRecurso(String ruta, int maxW, int maxH) {
        Image imagen = cargarImagen(ruta);
        if (imagen == null) {
            return null;
        }
        double escala = Math.min((double) maxW / imagen.getWidth(null), (double) maxH / imagen.getHeight(null));
        int w = (int) (imagen.getWidth(null) * escala);
        int h = (int) (imagen.getHeight(null) * escala);
        return new ImageIcon(imagen.getScaledInstance(w, h, Image.SCALE_SMOOTH));
    }

    /** Genera un ícono limpio de 18x18 px por código para botones y etiquetas. */
    public static ImageIcon crearIcono(Color color, String simbolo) {
        BufferedImage img = new BufferedImage(18, 18, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = img.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setColor(color);
        g.fillRoundRect(1, 1, 16, 16, 5, 5);
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 11));
        FontMetrics fm = g.getFontMetrics();
        int x = (18 - fm.stringWidth(simbolo)) / 2;
        int y = ((18 - fm.getHeight()) / 2) + fm.getAscent();
        g.drawString(simbolo, x, y);
        g.dispose();
        return new ImageIcon(img);
    }
}