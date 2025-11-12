package GUI;

import Control.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

public class AlbumGUI extends JFrame implements ActionListener {

    private static final String imagenDefault = "src/Imagenes/jugaroVacio.png";
    private ControladorPrincipal controladorPrincipal;
    private Usuario usuarioActual;
    private JLabel titulo;
    private JComboBox<String> boxLigas;
    private JComboBox<EquipoEnum> boxEquipos;
    private JPanel panelJugadores;
    private JPanel panelCuerpoTecnico;
    private JLabel lblCTTexto;
    private JScrollPane scrollJugadores;
    private JLabel lblInfoEquipo;
    private JLabel lblLogoEquipo;
    private JButton btnCerrarSesion;
    private Equipos equipoSeleccionado;
    private JPanel panelContenido;

    public AlbumGUI(Usuario usuario, ControladorPrincipal controladorPrincipal) {
        this.usuarioActual = usuario;
        this.controladorPrincipal = controladorPrincipal;
        inicializarComponentes();
        cargarLigas();
    }

    private void inicializarComponentes() {
        VentanaUtil.configurarVentana(this);
        setBounds(10, 10, 1350, 720);
        setResizable(false);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        panelContenido = new JPanel() {
            private ImageIcon imagenFondo = new ImageIcon("src/Imagenes/fondoAlbum.jpg");
            private Image img = imagenFondo.getImage().getScaledInstance(1350, 720, Image.SCALE_SMOOTH);

            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.8f));
                g2d.drawImage(img, 0, 0, this);
                g2d.dispose();
            }
        };
        panelContenido.setLayout(null);
        setContentPane(panelContenido);

        titulo = new JLabel("ÁLBUM DE ESTAMPILLAS", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 24));
        titulo.setForeground(Color.WHITE);
        titulo.setBounds(0, 15, 1350, 35);
        panelContenido.add(titulo);

        JLabel lblUsuario = new JLabel("Usuario: " + usuarioActual.getNombreUsuario() +
                " (" + usuarioActual.getTipoUsuario() + ")");
        lblUsuario.setFont(new Font("Arial", Font.PLAIN, 13));
        lblUsuario.setForeground(Color.WHITE);
        lblUsuario.setBounds(30, 55, 400, 20);
        panelContenido.add(lblUsuario);

        btnCerrarSesion = new JButton("Cerrar Sesión");
        btnCerrarSesion.setBounds(1200, 55, 120, 25);
        btnCerrarSesion.addActionListener(this);
        panelContenido.add(btnCerrarSesion);

        JPanel panelFiltros = new JPanel();
        panelFiltros.setLayout(null);
        panelFiltros.setBounds(30, 85, 1290, 55);
        panelFiltros.setBackground(new Color(255, 255, 255, 200));
        panelFiltros.setBorder(BorderFactory.createLineBorder(Color.WHITE, 2));
        panelContenido.add(panelFiltros);

        JLabel lblLiga = new JLabel("Liga:");
        lblLiga.setFont(new Font("Arial", Font.BOLD, 14));
        lblLiga.setBounds(20, 20, 60, 25);
        panelFiltros.add(lblLiga);

        boxLigas = new JComboBox<>();
        boxLigas.setBounds(80, 20, 250, 25);
        boxLigas.addActionListener(this);
        panelFiltros.add(boxLigas);

        JLabel lblEquipo = new JLabel("Equipo:");
        lblEquipo.setFont(new Font("Arial", Font.BOLD, 14));
        lblEquipo.setBounds(370, 20, 70, 25);
        panelFiltros.add(lblEquipo);

        boxEquipos = new JComboBox<>();
        boxEquipos.setBounds(450, 20, 300, 25);
        boxEquipos.addActionListener(this);
        panelFiltros.add(boxEquipos);

        panelCuerpoTecnico = new JPanel(new BorderLayout());
        panelCuerpoTecnico.setOpaque(false);
        panelCuerpoTecnico.setBorder(null);
        panelCuerpoTecnico.setBounds(30, 175, 800, 25);
        lblCTTexto = new JLabel("", SwingConstants.LEFT);
        lblCTTexto.setFont(new Font("Arial", Font.BOLD, 13));
        lblCTTexto.setForeground(Color.WHITE);
        panelCuerpoTecnico.add(lblCTTexto, BorderLayout.CENTER);
        panelContenido.add(panelCuerpoTecnico);

        lblInfoEquipo = new JLabel("Jugadores: 0/18");
        lblInfoEquipo.setFont(new Font("Arial", Font.BOLD, 13));
        lblInfoEquipo.setForeground(Color.WHITE);
        lblInfoEquipo.setBounds(1000, 175, 200, 25);
        lblInfoEquipo.setHorizontalAlignment(SwingConstants.RIGHT);
        panelContenido.add(lblInfoEquipo);

        lblLogoEquipo = new JLabel("", SwingConstants.CENTER);
        lblLogoEquipo.setBounds(1210, 150, 200, 50);
        lblLogoEquipo.setHorizontalAlignment(SwingConstants.CENTER);
        panelContenido.add(lblLogoEquipo);

        JPanel panelContenedor = new JPanel();
        panelContenedor.setLayout(new FlowLayout(FlowLayout.CENTER, 0, 0));
        panelContenedor.setOpaque(false);

        panelJugadores = new JPanel();
        panelJugadores.setLayout(new GridLayout(2, 9, 15, 15));
        panelJugadores.setOpaque(false);
        panelContenedor.add(panelJugadores);

        scrollJugadores = new JScrollPane(panelContenedor);
        scrollJugadores.setBounds(30, 210, 1290, 480);
        scrollJugadores.setBorder(null);
        scrollJugadores.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        scrollJugadores.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);
        scrollJugadores.setOpaque(false);
        scrollJugadores.getViewport().setOpaque(false);
        panelContenido.add(scrollJugadores);

        JLabel lblFooter = new JLabel("Haz clic en un jugador para ver su tarjeta completa", SwingConstants.CENTER);
        lblFooter.setFont(new Font("Arial", Font.ITALIC, 12));
        lblFooter.setForeground(Color.WHITE);
        lblFooter.setBounds(0, 700, 1350, 20);
        panelContenido.add(lblFooter);
    }

    private void cargarLigas() {
        boxLigas.removeAllItems();
        boxLigas.addItem("Liga MX Varonil");
        boxLigas.addItem("Liga MX Femenil");
        boxLigas.setSelectedIndex(0);
    }

    private void cargarEquiposPorLiga(String liga) {
        boxEquipos.removeAllItems();

        for (EquipoEnum equipo : EquipoEnum.values()) {
            if (equipo.getTipoLiga().equals(liga)) {
                boxEquipos.addItem(equipo);
            }
        }

        if (boxEquipos.getItemCount() > 0) {
            boxEquipos.setSelectedIndex(0);
        }
    }

    private void cargarJugadores() {
        panelJugadores.removeAll();
        lblCTTexto.setText("");
        lblLogoEquipo.setIcon(null);

        if (equipoSeleccionado == null) {

            for (int i = 0; i < 18; i++) {
                panelJugadores.add(crearCardVacio());
            }
            panelJugadores.revalidate();
            panelJugadores.repaint();
            return;
        }

        ArrayList<TarjetaJugador> jugadores = equipoSeleccionado.getTarjetas();
        ArrayList<String> cuerpoTecnico = equipoSeleccionado.getCuerpoTecnico();

        int limiteJugadores = Equipos.getLimiteTarjetas();

        lblInfoEquipo.setText("Jugadores: " + jugadores.size() + "/" + limiteJugadores);

        try {
            String rutaLogo = "src/" + equipoSeleccionado.getEquipo().getlogo();
            ImageIcon iconLogo = new ImageIcon(rutaLogo);
            Image imgLogo = iconLogo.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH);
            lblLogoEquipo.setIcon(new ImageIcon(imgLogo));
        } catch (Exception e) {
            lblLogoEquipo.setIcon(null);
            lblLogoEquipo.setText("?");
        }

        if (cuerpoTecnico.isEmpty()) {
            lblCTTexto.setText("Cuerpo técnico: (sin integrantes registrados)");
        } else {
            StringBuilder sb = new StringBuilder("Cuerpo técnico: ");
            for (int i = 0; i < cuerpoTecnico.size(); i++) {
                sb.append(cuerpoTecnico.get(i));
                if (i < cuerpoTecnico.size() - 1)
                    sb.append(" • ");
            }
            lblCTTexto.setText(sb.toString());
        }

        int cantidadJugadores = Math.min(jugadores.size(), 18);

        for (int i = 0; i < cantidadJugadores; i++) {
            panelJugadores.add(crearCardJugador(jugadores.get(i)));
        }

        for (int i = cantidadJugadores; i < 18; i++) {
            panelJugadores.add(crearCardVacio());
        }

        panelJugadores.revalidate();
        panelJugadores.repaint();
    }

    /**
     * Método público para recargar la vista del álbum.
     * Se llama cuando se agrega una nueva tarjeta desde AdminGUI.
     */
    public void recargarAlbum() {
        if (equipoSeleccionado != null) {

            EquipoEnum equipoEnum = equipoSeleccionado.getEquipo();
            equipoSeleccionado = controladorPrincipal.getControladorEquipos().buscarEquipoPorEnum(equipoEnum);
            cargarJugadores();
        }
    }

    private JPanel crearCardJugador(TarjetaJugador jugador) {
        JPanel card = new JPanel();
        card.setLayout(new BorderLayout());
        card.setPreferredSize(new Dimension(130, 220));
        card.setMinimumSize(new Dimension(130, 220));
        card.setMaximumSize(new Dimension(130, 220));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createLineBorder(new Color(0, 100, 0), 2));
        card.setCursor(new Cursor(Cursor.HAND_CURSOR));

        JLabel lblImagen = new JLabel();
        lblImagen.setPreferredSize(new Dimension(130, 180));
        lblImagen.setHorizontalAlignment(SwingConstants.CENTER);
        lblImagen.setVerticalAlignment(SwingConstants.CENTER);

        try {
            String rutaImagen = jugador.getImagenJugador();
            if (rutaImagen == null || rutaImagen.isEmpty()) {
                rutaImagen = imagenDefault;
            }

            ImageIcon icon = new ImageIcon(rutaImagen);
            Image img = icon.getImage().getScaledInstance(120, 170, Image.SCALE_SMOOTH);
            lblImagen.setIcon(new ImageIcon(img));
        } catch (Exception e) {
            try {
                ImageIcon icon = new ImageIcon(imagenDefault);
                Image img = icon.getImage().getScaledInstance(120, 170, Image.SCALE_SMOOTH);
                lblImagen.setIcon(new ImageIcon(img));
            } catch (Exception ex) {
                lblImagen.setText("Sin foto");
                lblImagen.setFont(new Font("Arial", Font.PLAIN, 11));
            }
        }

        card.add(lblImagen, BorderLayout.CENTER);

        JPanel panelInfo = new JPanel();
        panelInfo.setLayout(new GridLayout(2, 1));
        panelInfo.setBackground(new Color(0, 100, 0));

        JLabel lblNombre = new JLabel(jugador.getNombre(), SwingConstants.CENTER);
        lblNombre.setFont(new Font("Arial", Font.BOLD, 11));
        lblNombre.setForeground(Color.WHITE);

        JLabel lblNumero = new JLabel("#" + jugador.getNumero() + " - " + jugador.getPosicion(), SwingConstants.CENTER);
        lblNumero.setFont(new Font("Arial", Font.PLAIN, 10));
        lblNumero.setForeground(Color.YELLOW);

        panelInfo.add(lblNombre);
        panelInfo.add(lblNumero);

        card.add(panelInfo, BorderLayout.SOUTH);

        card.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                controladorPrincipal.getControladorGUI().mostrarTarjetaJugador(jugador);
            }

            @Override
            public void mouseEntered(MouseEvent e) {
                card.setBorder(BorderFactory.createLineBorder(Color.YELLOW, 3));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                card.setBorder(BorderFactory.createLineBorder(new Color(0, 100, 0), 2));
            }
        });

        return card;
    }

    private JPanel crearCardCuerpoTecnico(String nombre) {
        JPanel card = new JPanel();
        card.setLayout(new BorderLayout());
        card.setPreferredSize(new Dimension(160, 200));
        card.setBackground(new Color(50, 50, 50));
        card.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY, 2));

        JLabel lblIcono = new JLabel("CT", SwingConstants.CENTER);
        lblIcono.setFont(new Font("Arial", Font.BOLD, 40));
        lblIcono.setForeground(Color.WHITE);
        card.add(lblIcono, BorderLayout.CENTER);

        JPanel panelInfo = new JPanel();
        panelInfo.setLayout(new BorderLayout());
        panelInfo.setBackground(Color.DARK_GRAY);

        JLabel lblNombre = new JLabel(nombre, SwingConstants.CENTER);
        lblNombre.setFont(new Font("Arial", Font.BOLD, 11));
        lblNombre.setForeground(Color.WHITE);

        panelInfo.add(lblNombre, BorderLayout.CENTER);
        card.add(panelInfo, BorderLayout.SOUTH);

        return card;
    }

    private JPanel crearCardVacio() {
        JPanel card = new JPanel();
        card.setLayout(new BorderLayout());
        card.setPreferredSize(new Dimension(130, 220));
        card.setMinimumSize(new Dimension(130, 220));
        card.setMaximumSize(new Dimension(130, 220));
        card.setBackground(new Color(200, 200, 200));
        card.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));

        JLabel lblImagen = new JLabel();
        lblImagen.setHorizontalAlignment(SwingConstants.CENTER);
        lblImagen.setVerticalAlignment(SwingConstants.CENTER);

        try {
            ImageIcon icon = new ImageIcon(imagenDefault);
            Image img = icon.getImage().getScaledInstance(120, 170, Image.SCALE_SMOOTH);
            lblImagen.setIcon(new ImageIcon(img));
        } catch (Exception e) {
            lblImagen.setText("Vacío");
            lblImagen.setFont(new Font("Arial", Font.ITALIC, 13));
            lblImagen.setForeground(Color.GRAY);
        }

        card.add(lblImagen, BorderLayout.CENTER);

        return card;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == boxLigas) {
            String ligaSeleccionada = (String) boxLigas.getSelectedItem();
            if (ligaSeleccionada != null) {
                cargarEquiposPorLiga(ligaSeleccionada);
            }
        } else if (e.getSource() == boxEquipos) {
            EquipoEnum equipoEnum = (EquipoEnum) boxEquipos.getSelectedItem();
            if (equipoEnum != null) {
                equipoSeleccionado = controladorPrincipal.getControladorEquipos().buscarEquipoPorEnum(equipoEnum);
                cargarJugadores();
            }
        } else if (e.getSource() == btnCerrarSesion) {
            int confirmacion = JOptionPane.showConfirmDialog(
                    this,
                    "¿Desea cerrar sesión?",
                    "Confirmar",
                    JOptionPane.YES_NO_OPTION);
            if (confirmacion == JOptionPane.YES_OPTION) {
                dispose();
                controladorPrincipal.getControladorGUI().mostrarInicioSesion();
            }
        }
    }
}
