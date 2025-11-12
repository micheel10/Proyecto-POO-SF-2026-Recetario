package GUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import Control.*;

public class AgregarModificarTarjetaGUI extends JFrame implements ActionListener, MensajeError {

    private static final String IMAGEN_JUGADOR_DEFAULT = "/Imagenes/jugaroVacio.png";
    private JLabel titulo;
    private JComboBox<EquipoEnum> equipoComboBox;
    private JLabel imagenJugador, imagenEquipo;
    private JLabel tipoLigaValor;
    private JTextField nombreField, posicionField, numeroField;
    private JTextField nacionalidadField, edadField;
    private JLabel rutaImagenLabel;
    private JButton guardarBoton, cancelarBoton, seleccionarImagenBoton;
    private ControladorPrincipal controladorPrincipal;
    private String rutaImagenSeleccionada = "";
    private TarjetaJugador tarjetaModificar = null;

    public AgregarModificarTarjetaGUI(ControladorPrincipal controladorPrincipal) {
        this.controladorPrincipal = controladorPrincipal;
        inicializarComponentes();
    }

    public AgregarModificarTarjetaGUI(ControladorPrincipal controladorPrincipal, TarjetaJugador tarjetaModificar) {
        this.controladorPrincipal = controladorPrincipal;
        this.tarjetaModificar = tarjetaModificar;
        inicializarComponentes();
        inicializarCamposConTarjeta();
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
                g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.8f));
                g2d.drawImage(img, 0, 0, this);
                g2d.dispose();
            }
        };
        panelContenido.setLayout(null);
        setContentPane(panelContenido);

        titulo = new JLabel("AGREGAR/MODIFICAR TARJETA", SwingConstants.CENTER);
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

        JLabel equipoLabel = new JLabel("Equipo:");
        equipoLabel.setFont(new Font("Arial", Font.BOLD, 14));
        equipoLabel.setBounds(120, 20, 80, 25);
        panelInfo.add(equipoLabel);

        equipoComboBox = new JComboBox<>(EquipoEnum.values());
        equipoComboBox.setFont(new Font("Arial", Font.PLAIN, 14));
        equipoComboBox.setBounds(120, 50, 300, 30);
        equipoComboBox.addActionListener(this);
        panelInfo.add(equipoComboBox);

        JLabel tipoLigaLabel = new JLabel("Liga:");
        tipoLigaLabel.setFont(new Font("Arial", Font.BOLD, 12));
        tipoLigaLabel.setBounds(120, 85, 80, 20);
        panelInfo.add(tipoLigaLabel);

        tipoLigaValor = new JLabel();
        tipoLigaValor.setFont(new Font("Arial", Font.ITALIC, 12));
        tipoLigaValor.setForeground(new Color(80, 80, 80));
        tipoLigaValor.setBounds(160, 85, 250, 20);
        panelInfo.add(tipoLigaValor);

        imagenJugador = new JLabel();
        imagenJugador.setBounds(150, 120, 140, 180);
        imagenJugador.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        imagenJugador.setHorizontalAlignment(SwingConstants.CENTER);
        imagenJugador.setText("Foto");
        panelInfo.add(imagenJugador);

        actualizarDatosEquipoSeleccionado();

        cargarImagenJugador(IMAGEN_JUGADOR_DEFAULT);

        JLabel lblNombreTxt = new JLabel("Nombre:");
        lblNombreTxt.setFont(new Font("Arial", Font.BOLD, 12));
        lblNombreTxt.setBounds(20, 320, 100, 25);
        panelInfo.add(lblNombreTxt);

        nombreField = new JTextField();
        nombreField.setFont(new Font("Arial", Font.PLAIN, 12));
        nombreField.setBounds(120, 320, 300, 25);
        panelInfo.add(nombreField);

        JLabel lblPosicionTxt = new JLabel("Posición:");
        lblPosicionTxt.setFont(new Font("Arial", Font.BOLD, 12));
        lblPosicionTxt.setBounds(20, 355, 100, 25);
        panelInfo.add(lblPosicionTxt);

        posicionField = new JTextField();
        posicionField.setFont(new Font("Arial", Font.PLAIN, 12));
        posicionField.setBounds(120, 355, 300, 25);
        panelInfo.add(posicionField);

        JLabel lblNumeroTxt = new JLabel("Número:");
        lblNumeroTxt.setFont(new Font("Arial", Font.BOLD, 12));
        lblNumeroTxt.setBounds(20, 390, 100, 25);
        panelInfo.add(lblNumeroTxt);

        numeroField = new JTextField();
        numeroField.setFont(new Font("Arial", Font.PLAIN, 12));
        numeroField.setBounds(120, 390, 100, 25);
        panelInfo.add(numeroField);

        JLabel lblNacionalidadTxt = new JLabel("Nacionalidad:");
        lblNacionalidadTxt.setFont(new Font("Arial", Font.BOLD, 12));
        lblNacionalidadTxt.setBounds(20, 425, 100, 25);
        panelInfo.add(lblNacionalidadTxt);

        nacionalidadField = new JTextField();
        nacionalidadField.setFont(new Font("Arial", Font.PLAIN, 12));
        nacionalidadField.setBounds(120, 425, 100, 25);
        panelInfo.add(nacionalidadField);

        JLabel lblEdadTxt = new JLabel("Edad:");
        lblEdadTxt.setFont(new Font("Arial", Font.BOLD, 12));
        lblEdadTxt.setBounds(20, 460, 100, 25);
        panelInfo.add(lblEdadTxt);

        edadField = new JTextField();
        edadField.setFont(new Font("Arial", Font.PLAIN, 12));
        edadField.setBounds(120, 460, 100, 25);
        panelInfo.add(edadField);

        JLabel lblImagenTxt = new JLabel("Imagen:");
        lblImagenTxt.setFont(new Font("Arial", Font.BOLD, 12));
        lblImagenTxt.setBounds(240, 390, 100, 25);
        panelInfo.add(lblImagenTxt);

        seleccionarImagenBoton = new JButton("Seleccionar");
        seleccionarImagenBoton.setFont(new Font("Arial", Font.PLAIN, 10));
        seleccionarImagenBoton.setBounds(240, 415, 100, 25);
        seleccionarImagenBoton.addActionListener(this);
        panelInfo.add(seleccionarImagenBoton);

        rutaImagenLabel = new JLabel("Sin imagen");
        rutaImagenLabel.setFont(new Font("Arial", Font.PLAIN, 9));
        rutaImagenLabel.setBounds(240, 440, 180, 40);
        rutaImagenLabel.setToolTipText("Ruta de la imagen del jugador");
        panelInfo.add(rutaImagenLabel);

        guardarBoton = new JButton("Guardar");
        guardarBoton.setBounds(150, 600, 100, 35);
        guardarBoton.addActionListener(this);
        panelContenido.add(guardarBoton);

        cancelarBoton = new JButton("Cancelar");
        cancelarBoton.setBounds(270, 600, 100, 35);
        cancelarBoton.addActionListener(this);
        panelContenido.add(cancelarBoton);
    }

    private void inicializarCamposConTarjeta() {
        if (tarjetaModificar != null) {
            nombreField.setText(tarjetaModificar.getNombre());
            posicionField.setText(tarjetaModificar.getPosicion());
            numeroField.setText(String.valueOf(tarjetaModificar.getNumero()));
            nacionalidadField.setText(tarjetaModificar.getNacionalidad());
            edadField.setText(String.valueOf(tarjetaModificar.getEdad()));
            equipoComboBox.setSelectedItem(tarjetaModificar.getEquipo());
            rutaImagenSeleccionada = tarjetaModificar.getImagenJugador();
            cargarImagenJugador(rutaImagenSeleccionada);
            rutaImagenLabel.setText(
                    tarjetaModificar.getImagenJugador() != null ? tarjetaModificar.getImagenJugador() : "Sin imagen");
            rutaImagenLabel.setToolTipText(tarjetaModificar.getImagenJugador());
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == seleccionarImagenBoton) {
            JFileChooser fileChooser = new JFileChooser();
            fileChooser.setDialogTitle("Seleccionar imagen del jugador");
            fileChooser.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter(
                    "Imágenes (PNG, JPG, JPEG)", "png", "jpg", "jpeg"));

            int resultado = fileChooser.showOpenDialog(this);
            if (resultado == JFileChooser.APPROVE_OPTION) {
                rutaImagenSeleccionada = fileChooser.getSelectedFile().getAbsolutePath();
                String nombreArchivo = fileChooser.getSelectedFile().getName();
                rutaImagenLabel.setText("<html>" + nombreArchivo + "</html>");
                rutaImagenLabel.setToolTipText(rutaImagenSeleccionada);

                cargarImagenJugador(rutaImagenSeleccionada);
            }
            return;
        }

        if (e.getSource() == guardarBoton) {

            String nombre = nombreField.getText().trim();
            String posicion = posicionField.getText().trim();
            String numeroStr = numeroField.getText().trim();
            String nacionalidad = nacionalidadField.getText().trim();
            String edadStr = edadField.getText().trim();
            String rutaImagen = rutaImagenSeleccionada;

            EquipoEnum equipoSeleccionado = (EquipoEnum) equipoComboBox.getSelectedItem();

            if (nombre.isEmpty() || posicion.isEmpty() || numeroStr.isEmpty() ||
                    nacionalidad.isEmpty() || edadStr.isEmpty() || equipoSeleccionado == null) {
                MensajeError.super.mensaje("Por favor complete todos los campos obligatorios.");
                return;
            }

            try {
                int numero = Integer.parseInt(numeroStr);
                int edad = Integer.parseInt(edadStr);

                if (rutaImagen.isEmpty()) {
                    rutaImagen = IMAGEN_JUGADOR_DEFAULT; // recurso empaquetado
                }

                Equipos equipo = controladorPrincipal.getControladorEquipos().buscarEquipoPorEnum(equipoSeleccionado);

                if (equipo == null) {
                    MensajeError.super.mensaje("Error: El equipo seleccionado no existe.");
                    return;
                }

                if (tarjetaModificar == null) {

                    TarjetaJugador tarjetaExistente = controladorPrincipal.getControladorEquipos()
                            .buscarJugadorPorNumero(equipo, numero);
                    if (tarjetaExistente != null) {
                        MensajeError.super.mensaje("Ya existe un jugador con el número " + numero + " en este equipo.");
                        return;
                    }

                    TarjetaJugador nuevaTarjeta = new TarjetaJugador(nombre, equipoSeleccionado, posicion, nacionalidad,
                            rutaImagen, edad, numero);

                    controladorPrincipal.getControladorEquipos().agregarTarjetaAEquipo(equipo, nuevaTarjeta);
                    MensajeError.super.mensaje("Tarjeta guardada exitosamente.");
                } else {

                    TarjetaJugador nuevaTarjeta = new TarjetaJugador(nombre, equipoSeleccionado, posicion, nacionalidad,
                            rutaImagen, edad, numero);

                    controladorPrincipal.getControladorEquipos().modificarTarjetaDeEquipo(equipo, tarjetaModificar,
                            nuevaTarjeta);
                    MensajeError.super.mensaje("Tarjeta modificada exitosamente.");
                }

                controladorPrincipal.getControladorGUI().recargarAlbum();
                dispose();

            } catch (NumberFormatException ex) {
                MensajeError.super.mensaje("Error: El número y la edad deben ser valores numéricos válidos.");
            } catch (Exception ex) {
                MensajeError.super.mensaje("Error al guardar la tarjeta: " + ex.getMessage());
            }
        }

        if (e.getSource() == cancelarBoton) {
            dispose();
        }

        if (e.getSource() == equipoComboBox) {
            actualizarDatosEquipoSeleccionado();
        }
    }

    private void cargarImagenJugador(String ruta) {
        try {
            Image img = null;
            if (ruta == null || ruta.isEmpty()) {
                java.net.URL res = getClass().getResource(IMAGEN_JUGADOR_DEFAULT);
                if (res != null)
                    img = new ImageIcon(res).getImage();
            } else {
                if (ruta.startsWith("/")) {
                    java.net.URL res = getClass().getResource(ruta);
                    if (res != null)
                        img = new ImageIcon(res).getImage();
                } else {
                    java.io.File f = new java.io.File(ruta);
                    if (f.exists())
                        img = new ImageIcon(ruta).getImage();
                }
            }

            if (img != null) {
                Image esc = img.getScaledInstance(140, 180, Image.SCALE_SMOOTH);
                imagenJugador.setIcon(new ImageIcon(esc));
                imagenJugador.setText("");
            } else {
                imagenJugador.setIcon(null);
                imagenJugador.setText("Foto");
            }
        } catch (Exception ex) {
            imagenJugador.setIcon(null);
            imagenJugador.setText("Foto");
        }
    }

    private void actualizarDatosEquipoSeleccionado() {
        try {
            EquipoEnum seleccionado = (EquipoEnum) equipoComboBox.getSelectedItem();
            if (seleccionado == null)
                return;

            tipoLigaValor.setText(seleccionado.getTipoLiga());

            String logoPath = seleccionado.getlogo();
            java.net.URL logoURL = getClass().getResource(logoPath);
            if (logoURL != null) {
                ImageIcon iconEquipo = new ImageIcon(logoURL);
                Image imgEquipo = iconEquipo.getImage().getScaledInstance(80, 80, Image.SCALE_SMOOTH);
                imagenEquipo.setIcon(new ImageIcon(imgEquipo));
                imagenEquipo.setText("");
                imagenEquipo.setToolTipText(seleccionado.getNombreCompleto() + " — " + seleccionado.getTipoLiga());
            } else {
                imagenEquipo.setIcon(null);
                imagenEquipo.setText("Escudo");
                imagenEquipo.setToolTipText(null);
            }
        } catch (Exception ex) {
            tipoLigaValor.setText("");
            imagenEquipo.setIcon(null);
            imagenEquipo.setText("Escudo");
            imagenEquipo.setToolTipText(null);
        }
    }
}
