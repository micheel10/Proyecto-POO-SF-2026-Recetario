package GUI;

import java.awt.event.ActionEvent;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JTextField;
import Control.RolEnum;
import java.awt.Color;
import java.awt.Font;

public class RegistroGUI extends EntradaGUI implements ItemListener, MensajeError {
    private JComboBox tiposUsuario;
    private JTextField claveAdmin;
    private JLabel clave;

    private Control.ControladorPrincipal controladorPrincipal;

    public RegistroGUI(Control.ControladorPrincipal controladorPrincipal) {
        super(controladorPrincipal);
        this.controladorPrincipal = controladorPrincipal;
        sesion.setText("Registrarse");
        cambiar.setText("Volver");
        cambiar.setLocation(30, 500);
        aceptar.setLocation(200, 500);

        tiposUsuario = new JComboBox();
        for (RolEnum rol : RolEnum.values()) {
            tiposUsuario.addItem(rol);
        }
        tiposUsuario.setBounds(30, 450, 150, 30);
        tiposUsuario.addItemListener(this);
        add(tiposUsuario);

        clave = new JLabel("Clave Admin:");
        clave.setBounds(30, 400, 100, 30);
        clave.setForeground(Color.WHITE);
        clave.setFont(new Font("Arial", Font.BOLD, 14));
        clave.setOpaque(false);

        claveAdmin = new JTextField();
        claveAdmin.setBounds(150, 400, 150, 30);
        add(clave);
        add(claveAdmin);
        clave.setVisible(false);
        claveAdmin.setVisible(false);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == aceptar) {
            String usuario = usuarioEntrada.getText().toLowerCase().trim();
            String contrasenia = contraseniaEntrada.getText().trim();
            if (contrasenia.equals("") || usuario.equals("")) {
                MensajeError.super.mensaje("Por favor, complete todos los campos.");
                return;
            } else {
                if (!controladorPrincipal.getControladorUsuario().validarUsuario(usuario)) {
                    if (clave.isVisible()) {
                        if (claveAdmin.getText().trim().equals("ADM9")) {
                            controladorPrincipal.getControladorUsuario().crearUsuario(usuario, contrasenia,
                                    RolEnum.ADMINISTRADOR);
                            controladorPrincipal.getControladorGUI().ocultarRegistro();
                            controladorPrincipal.getControladorGUI().mostrarInicioSesion();
                        } else {
                            MensajeError.super.mensaje("Clave de administrador incorrecta.");
                        }
                    } else {
                        controladorPrincipal.getControladorUsuario().crearUsuario(usuario, contrasenia,
                                (RolEnum) tiposUsuario.getSelectedItem());
                        controladorPrincipal.getControladorGUI().ocultarRegistro();
                        controladorPrincipal.getControladorGUI().mostrarInicioSesion();
                    }
                } else {
                    MensajeError.super.mensaje("Este usuario ya existe.");
                }
            }
        }
        if (e.getSource() == cambiar) {
            controladorPrincipal.getControladorGUI().mostrarInicioSesion();
            controladorPrincipal.getControladorGUI().ocultarRegistro();
        }
    }

    @Override
    public void itemStateChanged(ItemEvent e) {
        if (e.getSource() == tiposUsuario) {
            RolEnum rolSeleccionado = (RolEnum) tiposUsuario.getSelectedItem();
            if (rolSeleccionado == RolEnum.ADMINISTRADOR) {
                clave.setVisible(true);
                claveAdmin.setVisible(true);
            } else {
                clave.setVisible(false);
                claveAdmin.setVisible(false);
            }
        }
    }

    public void limpiarCampos() {
        usuarioEntrada.setText("");
        contraseniaEntrada.setText("");
        tiposUsuario.setSelectedIndex(0);
        clave.setVisible(false);
        claveAdmin.setVisible(false);
    }

}
