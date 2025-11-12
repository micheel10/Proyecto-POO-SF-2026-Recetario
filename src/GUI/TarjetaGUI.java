package GUI;

import Control.*;
import javax.swing.*;
import java.io.File;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TarjetaGUI extends JFrame implements ActionListener, MensajeError {

    private static final String IMAGEN_JUGADOR_DEFAULT = "/Imagenes/jugaroVacio.png";
    private TarjetaJugador tarjeta;
    private JLabel titulo;
    private JLabel equipo;
    private JLabel tipoLigaValor;
    private JLabel imagenJugador, imagenEquipo;
    private JLabel nombreValor, posicionValor, numeroValor;
    private JLabel nacionalidadValor, edadValor;
    private JButton cerrarBoton;

    public TarjetaGUI(TarjetaJugador tarjeta) {
        this.tarjeta = tarjeta;

        inicializarComponentes();
        cargarDatos();
    }

    private void inicializarComponentes() {
        VentanaUtil.configurarVentana(this);
        setBounds(100, 100, 500, 700);
        setResizable(false);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JPanel panelContenido = new JPanel() {
            private ImageIcon imagenFondo = new ImageIcon("src/Imagenes/fondotarjetas.png");
            private Image img = imagenFondo.getImage().getScaledInstance(500, 700, Image.SCALE_SMOOTH);

            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.6f));
                g2d.drawImage(img, 0, 0, this);
                g2d.dispose();
            }
        };
        panelContenido.setLayout(null);
        setContentPane(panelContenido);

        titulo = new JLabel("TARJETA DE JUGADOR", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 20));
        titulo.setBounds(0, 20, 500, 30);
        panelContenido.add(titulo);

        JPanel panelInfo = new JPanel();
        panelInfo.setLayout(null);
        panelInfo.setBounds(30, 70, 440, 500);

        panelInfo.setOpaque(false);
        panelInfo.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY, 2));
        panelContenido.add(panelInfo);

        imagenEquipo = new JLabel();
        imagenEquipo.setBounds(20, 20, 80, 80);
        imagenEquipo.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        imagenEquipo.setHorizontalAlignment(SwingConstants.CENTER);
        imagenEquipo.setText("Escudo");
        panelInfo.add(imagenEquipo);

        equipo = new JLabel("Equipo:");
        equipo.setFont(new Font("Arial", Font.BOLD, 14));
        equipo.setBounds(120, 20, 300, 25);
        panelInfo.add(equipo);

        JLabel tipoLigaLabel = new JLabel("Liga:");
        tipoLigaLabel.setFont(new Font("Arial", Font.BOLD, 12));
        tipoLigaLabel.setForeground(new Color(25, 25, 25));
        tipoLigaLabel.setBounds(120, 50, 50, 20);
        panelInfo.add(tipoLigaLabel);

        tipoLigaValor = new JLabel();
        tipoLigaValor.setFont(new Font("Arial", Font.ITALIC, 12));
        tipoLigaValor.setForeground(new Color(30, 30, 30));
        tipoLigaValor.setBounds(170, 50, 250, 20);
        panelInfo.add(tipoLigaValor);

        imagenJugador = new JLabel();
        imagenJugador.setBounds(150, 120, 140, 180);
        imagenJugador.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        imagenJugador.setHorizontalAlignment(SwingConstants.CENTER);
        imagenJugador.setText("Foto");
        panelInfo.add(imagenJugador);

        JLabel lblNombreTxt = new JLabel("Nombre:");
        lblNombreTxt.setFont(new Font("Arial", Font.BOLD, 12));
        lblNombreTxt.setBounds(20, 320, 100, 25);
        panelInfo.add(lblNombreTxt);

        nombreValor = new JLabel();
        nombreValor.setFont(new Font("Arial", Font.PLAIN, 12));
        nombreValor.setBounds(120, 320, 300, 25);
        panelInfo.add(nombreValor);

        JLabel lblPosicionTxt = new JLabel("Posición:");
        lblPosicionTxt.setFont(new Font("Arial", Font.BOLD, 12));
        lblPosicionTxt.setBounds(20, 355, 100, 25);
        panelInfo.add(lblPosicionTxt);

        posicionValor = new JLabel();
        posicionValor.setFont(new Font("Arial", Font.PLAIN, 12));
        posicionValor.setBounds(120, 355, 300, 25);
        panelInfo.add(posicionValor);

        JLabel lblNumeroTxt = new JLabel("Número:");
        lblNumeroTxt.setFont(new Font("Arial", Font.BOLD, 12));
        lblNumeroTxt.setBounds(20, 390, 100, 25);
        panelInfo.add(lblNumeroTxt);

        numeroValor = new JLabel();
        numeroValor.setFont(new Font("Arial", Font.PLAIN, 12));
        numeroValor.setBounds(120, 390, 100, 25);
        panelInfo.add(numeroValor);

        JLabel lblNacionalidadTxt = new JLabel("Nacionalidad:");
        lblNacionalidadTxt.setFont(new Font("Arial", Font.BOLD, 12));
        lblNacionalidadTxt.setBounds(20, 425, 100, 25);
        panelInfo.add(lblNacionalidadTxt);

        nacionalidadValor = new JLabel();
        nacionalidadValor.setFont(new Font("Arial", Font.PLAIN, 12));
        nacionalidadValor.setBounds(120, 425, 200, 25);
        panelInfo.add(nacionalidadValor);

        JLabel lblEdadTxt = new JLabel("Edad:");
        lblEdadTxt.setFont(new Font("Arial", Font.BOLD, 12));
        lblEdadTxt.setBounds(20, 460, 100, 25);
        panelInfo.add(lblEdadTxt);

        edadValor = new JLabel();
        edadValor.setFont(new Font("Arial", Font.PLAIN, 12));
        edadValor.setBounds(120, 460, 100, 25);
        panelInfo.add(edadValor);

        cerrarBoton = new JButton("Cerrar");
        cerrarBoton.setBounds(200, 600, 100, 35);
        cerrarBoton.addActionListener(this);
        panelContenido.add(cerrarBoton);
    }

    private void cargarDatos() {
        if (tarjeta != null) {
            equipo.setText("Equipo: " + tarjeta.getEquipo().getNombreCompleto());
            tipoLigaValor.setText(tarjeta.getEquipo().getTipoLiga());
            nombreValor.setText(tarjeta.getNombre());
            posicionValor.setText(tarjeta.getPosicion());
            numeroValor.setText(String.valueOf(tarjeta.getNumero()));
            nacionalidadValor.setText(tarjeta.getNacionalidad());
            edadValor.setText(String.valueOf(tarjeta.getEdad()) + " años");

            cargarImagenes();
        }
    }

    private void cargarImagenes() {

        String rutaJugador = tarjeta.getImagenJugador();
        if (rutaJugador == null || rutaJugador.isEmpty())
            rutaJugador = IMAGEN_JUGADOR_DEFAULT;
        ImageIcon iconJugador = cargarIconoRecurso(rutaJugador, 140, 180);
        if (iconJugador != null) {
            imagenJugador.setIcon(iconJugador);
            imagenJugador.setText("");
        } else {
            imagenJugador.setIcon(null);
            imagenJugador.setText("Sin imagen");
        }

        String rutaLogo = tarjeta.getEquipo() != null ? tarjeta.getEquipo().getlogo() : null;
        ImageIcon iconEquipo = cargarIconoRecurso(rutaLogo, 80, 80);
        if (iconEquipo != null) {
            imagenEquipo.setIcon(iconEquipo);
            imagenEquipo.setText("");
            imagenEquipo.setToolTipText(
                    tarjeta.getEquipo().getNombreCompleto() + " — " + tarjeta.getEquipo().getTipoLiga());
        } else {
            imagenEquipo.setIcon(null);
            imagenEquipo.setText("Escudo");
            imagenEquipo.setToolTipText(null);
        }
    }

    private ImageIcon cargarIconoRecurso(String path, int w, int h) {
        if (path == null || path.trim().isEmpty())
            return null;
        try {

            File f = new File(path);
            if (f.exists() && f.isFile()) {
                ImageIcon raw = new ImageIcon(path);
                Image scaled = raw.getImage().getScaledInstance(w, h, Image.SCALE_SMOOTH);
                return new ImageIcon(scaled);
            }

            String normalized = path.startsWith("/") ? path : "/" + path;
            java.net.URL url = getClass().getResource(normalized);
            if (url == null)
                return null;
            ImageIcon raw = new ImageIcon(url);
            Image scaled = raw.getImage().getScaledInstance(w, h, Image.SCALE_SMOOTH);
            return new ImageIcon(scaled);
        } catch (Exception e) {
            return null;
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == cerrarBoton) {
            dispose();
        }
    }
}
