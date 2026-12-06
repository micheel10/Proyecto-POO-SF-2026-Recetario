package GUI;

import Control.ControladorPrincipal;
import Control.Receta;
import Control.Usuario;

public class ControladorGUI {
    private InicioSesionGUI inicioSesion;
    private RegistroGUI registro;
    private RecetarioGUI recetario;
    private AdminGUI adminPanel;
    private ControladorPrincipal controladorPrincipal;
    private Usuario usuarioAdmin;

    public ControladorGUI(ControladorPrincipal controladorPrincipal) {
        this.controladorPrincipal = controladorPrincipal;
    }

    // ---------- Inicio de sesión ----------
    public void mostrarInicioSesion() {
        if (inicioSesion == null) {
            inicioSesion = new InicioSesionGUI(controladorPrincipal);
        }
        inicioSesion.setVisible(true);
    }

    public void ocultarInicioSesion() {
        if (inicioSesion != null) {
            inicioSesion.setVisible(false);
            inicioSesion.limpiarCampos();
        }
    }

    // ---------- Registro ----------
    public void mostrarRegistro() {
        if (registro == null) {
            registro = new RegistroGUI(controladorPrincipal);
        }
        registro.setVisible(true);
    }

    public void ocultarRegistro() {
        if (registro != null) {
            registro.setVisible(false);
            registro.limpiarCampos();
        }
    }

    // ---------- Panel del administrador ----------
    public void setUsuarioAdmin(Usuario usuario) {
        this.usuarioAdmin = usuario;
    }

    public void mostrarAdminPanel() {
        if (adminPanel == null) {
            adminPanel = new AdminGUI(controladorPrincipal, usuarioAdmin);
        }
        adminPanel.setVisible(true);
    }

    public void ocultarAdminPanel() {
        if (adminPanel != null) {
            adminPanel.setVisible(false);
        }
    }

    // ---------- Recetario ----------
    public void mostrarRecetario(Usuario usuario) {
        if (usuario != null) {
            if (recetario == null || !recetario.isVisible()) {
                recetario = new RecetarioGUI(usuario, controladorPrincipal);
            }
            recetario.setVisible(true);
        }
    }

    public void ocultarRecetario() {
        if (recetario != null) {
            recetario.setVisible(false);
        }
    }

    public void recargarRecetario() {
        if (recetario != null && recetario.isVisible()) {
            recetario.recargarRecetario();
        }
    }

    // ---------- Detalle y formulario de recetas ----------
    public void mostrarReceta(Receta receta) {
        if (receta != null) {
            RecetaGUI recetaGUI = new RecetaGUI(receta, controladorPrincipal);
            recetaGUI.setVisible(true);
        }
    }

    public void mostrarFormularioReceta(Receta receta) {
        AgregarModificarRecetaGUI formulario;
        if (receta == null) {
            formulario = new AgregarModificarRecetaGUI(controladorPrincipal);
        } else {
            formulario = new AgregarModificarRecetaGUI(controladorPrincipal, receta);
        }
        formulario.setVisible(true);
    }

    // ---------- Cierre de sesión ----------
    public void cerrarSesion() {
        if (recetario != null) {
            recetario.dispose();
            recetario = null;
        }
        if (adminPanel != null) {
            adminPanel.dispose();
            adminPanel = null;
        }
        usuarioAdmin = null;
        mostrarInicioSesion();
    }
}