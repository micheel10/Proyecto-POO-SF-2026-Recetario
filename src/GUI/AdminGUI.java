package GUI;

import javax.swing.JFrame;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.ImageIcon;
import java.awt.Image;
import java.awt.Graphics2D;
import java.awt.AlphaComposite;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.util.ArrayList;
import Control.EquipoEnum;
import Control.Equipos;
import Control.TarjetaJugador;

public class AdminGUI extends JFrame implements ActionListener {
    private JButton añadirBoton;
    private JButton modificarBoton;
    private JLabel consultarLabel;
    private JComboBox<EquipoEnum> equipoComboBox;
    private JButton consultarBoton;
    private JButton eliminarBoton;
    private JButton verAlbumBoton;
    private JTextField numJugadorField;
    private JButton agregarCuerpoTecnicoBoton;
    private JLabel agregarCuerpoTecnicoLabel;
    private JButton eliminarCuerpoTecnicoBoton;
    private JLabel eliminarCuerpoTecnicoLabel;
    private Control.ControladorPrincipal controladorPrincipal;
    private Control.Usuario usuarioActual;

    public AdminGUI(Control.ControladorPrincipal controladorPrincipal, Control.Usuario usuarioActual) {
        this.controladorPrincipal = controladorPrincipal;
        this.usuarioActual = usuarioActual;
        VentanaUtil.configurarVentana(this);
        setBounds(0, 0, 420, 585);
        setResizable(false);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel panelConFondo = new JPanel() {
            private ImageIcon imagenFondo = new ImageIcon(getClass().getResource("/Imagenes/fondoajustesadmin.png"));
            private Image img = imagenFondo.getImage().getScaledInstance(420, 585, Image.SCALE_SMOOTH);

            @Override
            protected void paintComponent(java.awt.Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.8f));
                g2d.drawImage(img, 0, 0, this);
                g2d.dispose();
            }
        };
        panelConFondo.setLayout(null);
        setContentPane(panelConFondo);

        JLabel tarjetasLabel = new JLabel("Tarjetas de Jugador");
        tarjetasLabel.setBounds(85, 30, 250, 20);
        tarjetasLabel.setHorizontalAlignment(JLabel.CENTER);
        panelConFondo.add(tarjetasLabel);

        añadirBoton = new JButton("Añadir tarjeta");
        añadirBoton.setBounds(135, 60, 150, 30);
        añadirBoton.addActionListener(this);
        panelConFondo.add(añadirBoton);

        modificarBoton = new JButton("Modificar");
        modificarBoton.setBounds(135, 310, 150, 30);
        modificarBoton.addActionListener(this);
        panelConFondo.add(modificarBoton);

        consultarLabel = new JLabel("Consultar / Modificar / Eliminar");
        consultarLabel.setBounds(85, 110, 250, 30);
        consultarLabel.setHorizontalAlignment(JLabel.CENTER);
        panelConFondo.add(consultarLabel);

        agregarCuerpoTecnicoLabel = new JLabel("Agregar Miembro del Cuerpo Tecnico");
        agregarCuerpoTecnicoLabel.setBounds(40, 145, 240, 30);
        agregarCuerpoTecnicoLabel.setHorizontalAlignment(JLabel.LEFT);
        panelConFondo.add(agregarCuerpoTecnicoLabel);

        agregarCuerpoTecnicoBoton = new JButton("Agregar");
        agregarCuerpoTecnicoBoton.setBounds(285, 145, 80, 30);
        agregarCuerpoTecnicoBoton.addActionListener(this);
        panelConFondo.add(agregarCuerpoTecnicoBoton);

        eliminarCuerpoTecnicoLabel = new JLabel("Eliminar Miembro del Cuerpo Tecnico");
        eliminarCuerpoTecnicoLabel.setBounds(40, 180, 240, 30);
        eliminarCuerpoTecnicoLabel.setHorizontalAlignment(JLabel.LEFT);
        panelConFondo.add(eliminarCuerpoTecnicoLabel);

        eliminarCuerpoTecnicoBoton = new JButton("Eliminar");
        eliminarCuerpoTecnicoBoton.setBounds(285, 180, 80, 30);
        eliminarCuerpoTecnicoBoton.addActionListener(this);
        panelConFondo.add(eliminarCuerpoTecnicoBoton);

        JLabel equipoLabel = new JLabel("Equipo:");
        equipoLabel.setBounds(40, 215, 110, 30);
        equipoLabel.setHorizontalAlignment(JLabel.LEFT);
        panelConFondo.add(equipoLabel);

        equipoComboBox = new JComboBox<>(EquipoEnum.values());
        equipoComboBox.setBounds(160, 215, 200, 30);
        panelConFondo.add(equipoComboBox);

        JLabel numJugadorLabel = new JLabel("No. de Jugador:");
        numJugadorLabel.setBounds(40, 250, 110, 30);
        numJugadorLabel.setHorizontalAlignment(JLabel.LEFT);
        panelConFondo.add(numJugadorLabel);

        numJugadorField = new JTextField();
        numJugadorField.setBounds(160, 250, 150, 30);
        panelConFondo.add(numJugadorField);

        modificarBoton.setBounds(135, 310, 150, 30);

        consultarBoton = new JButton("Consultar");
        consultarBoton.setBounds(135, 355, 150, 30);
        consultarBoton.addActionListener(this);
        panelConFondo.add(consultarBoton);

        eliminarBoton = new JButton("Eliminar");
        eliminarBoton.setBounds(135, 400, 150, 30);
        eliminarBoton.addActionListener(this);
        panelConFondo.add(eliminarBoton);

        verAlbumBoton = new JButton("Ver album");
        verAlbumBoton.setBounds(110, 450, 200, 50);
        verAlbumBoton.addActionListener(this);
        panelConFondo.add(verAlbumBoton);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == modificarBoton) {

            EquipoEnum equipoSeleccionado = (EquipoEnum) equipoComboBox.getSelectedItem();

            String numeroTexto = numJugadorField.getText().trim();

            if (equipoSeleccionado == null) {
                JOptionPane.showMessageDialog(this,
                        "Por favor seleccione un equipo.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (numeroTexto.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Por favor ingrese el número del jugador.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            try {
                int numeroJugador = Integer.parseInt(numeroTexto);

                Equipos equipo = controladorPrincipal.getControladorEquipos().buscarEquipoPorEnum(equipoSeleccionado);
                if (equipo == null) {
                    JOptionPane.showMessageDialog(this,
                            "Equipo no encontrado.",
                            "Error",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }

                TarjetaJugador jugador = controladorPrincipal.getControladorEquipos().buscarJugadorPorNumero(equipo,
                        numeroJugador);
                if (jugador == null) {
                    JOptionPane.showMessageDialog(this,
                            "No se encontró un jugador con el número " + numeroJugador + " en el equipo "
                                    + equipoSeleccionado.getNombreCompleto() + ".",
                            "Jugador no encontrado",
                            JOptionPane.INFORMATION_MESSAGE);
                    return;
                }

                AgregarModificarTarjetaGUI modificarGUI = new AgregarModificarTarjetaGUI(controladorPrincipal, jugador);
                modificarGUI.setVisible(true);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,
                        "El número de jugador debe ser un valor numérico válido.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        }
        if (e.getSource() == verAlbumBoton) {
            controladorPrincipal.getControladorGUI().mostrarAlbum(usuarioActual);
            controladorPrincipal.getControladorGUI().ocultarAdminPanel();
        }

        if (e.getSource() == agregarCuerpoTecnicoBoton) {

            EquipoEnum equipoSeleccionado = (EquipoEnum) equipoComboBox.getSelectedItem();

            if (equipoSeleccionado == null) {
                JOptionPane.showMessageDialog(this,
                        "Por favor seleccione un equipo.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            String nombreMiembro = JOptionPane.showInputDialog(this,
                    "Ingrese el nombre del miembro del cuerpo técnico:",
                    "Agregar Cuerpo Técnico",
                    JOptionPane.PLAIN_MESSAGE);

            if (nombreMiembro == null || nombreMiembro.trim().isEmpty()) {
                return;
            }

            Equipos equipo = controladorPrincipal.getControladorEquipos().buscarEquipoPorEnum(equipoSeleccionado);

            if (equipo == null) {
                JOptionPane.showMessageDialog(this,
                        "Equipo no encontrado.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (equipo.cuerpoTecnicoEstaLleno()) {
                JOptionPane.showMessageDialog(this,
                        "El cuerpo técnico del equipo " + equipoSeleccionado.getNombreCompleto() + " está lleno.\n" +
                                "Límite: " + Equipos.getLimiteCuerpoTecnico() + " miembros.",
                        "Límite alcanzado",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }

            controladorPrincipal.getControladorEquipos().agregarCuerpoTecnicoAEquipo(equipo, nombreMiembro.trim());

            JOptionPane.showMessageDialog(this,
                    "Miembro del cuerpo técnico agregado exitosamente al equipo "
                            + equipoSeleccionado.getNombreCompleto() + ".",
                    "Éxito",
                    JOptionPane.INFORMATION_MESSAGE);
        }

        if (e.getSource() == eliminarCuerpoTecnicoBoton) {

            EquipoEnum equipoSeleccionado = (EquipoEnum) equipoComboBox.getSelectedItem();

            if (equipoSeleccionado == null) {
                JOptionPane.showMessageDialog(this,
                        "Por favor seleccione un equipo.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            Equipos equipo = controladorPrincipal.getControladorEquipos().buscarEquipoPorEnum(equipoSeleccionado);

            if (equipo == null) {
                JOptionPane.showMessageDialog(this,
                        "Equipo no encontrado.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            ArrayList<String> cuerpoTecnico = controladorPrincipal.getControladorEquipos().obtenerCuerpoTecnico(equipo);

            if (cuerpoTecnico.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "El equipo " + equipoSeleccionado.getNombreCompleto()
                                + " no tiene miembros en el cuerpo técnico.",
                        "Sin miembros",
                        JOptionPane.INFORMATION_MESSAGE);
                return;
            }

            String[] miembros = cuerpoTecnico.toArray(new String[0]);

            String miembroSeleccionado = (String) JOptionPane.showInputDialog(this,
                    "Seleccione el miembro a eliminar:",
                    "Eliminar Cuerpo Técnico",
                    JOptionPane.PLAIN_MESSAGE,
                    null,
                    miembros,
                    miembros[0]);

            if (miembroSeleccionado == null) {
                return;
            }

            int confirmacion = JOptionPane.showConfirmDialog(this,
                    "¿Está seguro de eliminar a " + miembroSeleccionado + " del cuerpo técnico?",
                    "Confirmar eliminación",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE);

            if (confirmacion == JOptionPane.YES_OPTION) {

                controladorPrincipal.getControladorEquipos().eliminarCuerpoTecnicoDeEquipo(equipo, miembroSeleccionado);

                JOptionPane.showMessageDialog(this,
                        "Miembro del cuerpo técnico eliminado exitosamente.",
                        "Éxito",
                        JOptionPane.INFORMATION_MESSAGE);
            }
        }

        if (e.getSource() == añadirBoton) {
            AgregarModificarTarjetaGUI agregarGUI = new AgregarModificarTarjetaGUI(controladorPrincipal);
            agregarGUI.setVisible(true);
        }

        if (e.getSource() == consultarBoton) {

            EquipoEnum equipoSeleccionado = (EquipoEnum) equipoComboBox.getSelectedItem();

            String numeroTexto = numJugadorField.getText().trim();

            if (equipoSeleccionado == null) {
                JOptionPane.showMessageDialog(this,
                        "Por favor seleccione un equipo.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (numeroTexto.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Por favor ingrese el número del jugador.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            try {
                int numeroJugador = Integer.parseInt(numeroTexto);

                Equipos equipo = controladorPrincipal.getControladorEquipos().buscarEquipoPorEnum(equipoSeleccionado);

                if (equipo == null) {
                    JOptionPane.showMessageDialog(this,
                            "Equipo no encontrado.",
                            "Error",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }

                TarjetaJugador jugador = controladorPrincipal.getControladorEquipos().buscarJugadorPorNumero(equipo,
                        numeroJugador);

                if (jugador == null) {
                    JOptionPane.showMessageDialog(this,
                            "No se encontró un jugador con el número " + numeroJugador + " en el equipo "
                                    + equipoSeleccionado.getNombreCompleto() + ".",
                            "Jugador no encontrado",
                            JOptionPane.INFORMATION_MESSAGE);
                    return;
                }

                TarjetaGUI tarjetaGUI = new TarjetaGUI(jugador);
                tarjetaGUI.setVisible(true);

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,
                        "El número de jugador debe ser un valor numérico válido.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        }

        if (e.getSource() == eliminarBoton) {

            EquipoEnum equipoSeleccionado = (EquipoEnum) equipoComboBox.getSelectedItem();

            String numeroTexto = numJugadorField.getText().trim();

            if (equipoSeleccionado == null) {
                JOptionPane.showMessageDialog(this,
                        "Por favor seleccione un equipo.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (numeroTexto.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Por favor ingrese el número del jugador.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            try {
                int numeroJugador = Integer.parseInt(numeroTexto);

                Equipos equipo = controladorPrincipal.getControladorEquipos().buscarEquipoPorEnum(equipoSeleccionado);

                if (equipo == null) {
                    JOptionPane.showMessageDialog(this,
                            "Equipo no encontrado.",
                            "Error",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }

                TarjetaJugador jugador = controladorPrincipal.getControladorEquipos().buscarJugadorPorNumero(equipo,
                        numeroJugador);

                if (jugador == null) {
                    JOptionPane.showMessageDialog(this,
                            "No se encontró un jugador con el número " + numeroJugador + " en el equipo "
                                    + equipoSeleccionado.getNombreCompleto() + ".",
                            "Jugador no encontrado",
                            JOptionPane.INFORMATION_MESSAGE);
                    return;
                }

                int confirmacion = JOptionPane.showConfirmDialog(this,
                        "¿Está seguro de eliminar la tarjeta del jugador " + jugador.getNombre() + " (No. "
                                + numeroJugador + ")?",
                        "Confirmar eliminación",
                        JOptionPane.YES_NO_OPTION,
                        JOptionPane.WARNING_MESSAGE);

                if (confirmacion == JOptionPane.YES_OPTION) {

                    controladorPrincipal.getControladorEquipos().eliminarTarjetaDeEquipo(equipo, jugador);

                    JOptionPane.showMessageDialog(this,
                            "Tarjeta del jugador " + jugador.getNombre() + " eliminada exitosamente.",
                            "Éxito",
                            JOptionPane.INFORMATION_MESSAGE);

                    numJugadorField.setText("");
                }

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,
                        "El número de jugador debe ser un valor numérico válido.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
