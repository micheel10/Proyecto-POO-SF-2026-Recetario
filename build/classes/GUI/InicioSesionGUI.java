package GUI;

import java.awt.event.ActionEvent;

public class InicioSesionGUI extends EntradaGUI implements MensajeError {

    private Control.ControladorPrincipal controladorPrincipal;

    public InicioSesionGUI(Control.ControladorPrincipal controladorPrincipal) {
        super(controladorPrincipal);
        this.controladorPrincipal = controladorPrincipal;
        sesion.setText("Iniciar Sesion");
        cambiar.setText("Registrarse");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == aceptar) {
            String usuario = usuarioEntrada.getText().toLowerCase().trim();
            String contrasenia = contraseniaEntrada.getText().trim();
            if ((usuario.equals("") || contrasenia.equals(""))) {
                MensajeError.super.mensaje("Por favor complete todos los campos.");
            } else {
                if (controladorPrincipal.getControladorUsuario().validarUsuario(usuario)) {
                    if (controladorPrincipal.getControladorUsuario().validarContrasenia(usuario, contrasenia)) {
                        Control.Usuario usuarioAutenticado = controladorPrincipal.getControladorUsuario()
                                .obtenerUsuario(usuario);
                        controladorPrincipal.getControladorGUI().ocultarInicioSesion();

                        if (usuarioAutenticado.getTipoUsuario() == Control.RolEnum.ADMINISTRADOR) {
                            controladorPrincipal.getControladorGUI().setUsuarioAdmin(usuarioAutenticado);
                            controladorPrincipal.getControladorGUI().mostrarAdminPanel();
                        } else {
                            controladorPrincipal.getControladorGUI().mostrarAlbum(usuarioAutenticado);
                        }
                    } else {
                        MensajeError.super.mensaje("Contraseña incorrecta.");
                    }
                } else {
                    MensajeError.super.mensaje("El usuario no existe.");
                }
            }
        }
        if (e.getSource() == cambiar) {
            controladorPrincipal.getControladorGUI().mostrarRegistro();
            controladorPrincipal.getControladorGUI().ocultarInicioSesion();
        }
    }

    public void limpiarCampos() {
        usuarioEntrada.setText("");
        contraseniaEntrada.setText("");
    }

}
