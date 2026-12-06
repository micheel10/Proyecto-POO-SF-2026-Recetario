package Control;

import Archivos.GestorArchivos;
import GUI.ControladorGUI;

public class ControladorPrincipal {
    private GestorArchivos gestorArchivos;
    private ControladorUsuario controladorUsuario;
    private ControladorRecetas controladorRecetas;
    private ControladorGUI controladorGUI;

    public ControladorPrincipal() {
        gestorArchivos = new GestorArchivos();
        controladorUsuario = new ControladorUsuario(gestorArchivos);
        controladorRecetas = new ControladorRecetas(gestorArchivos);
        controladorGUI = new ControladorGUI(this);
    }

    public GestorArchivos getGestorArchivos() {
        return gestorArchivos;
    }

    public ControladorUsuario getControladorUsuario() {
        return controladorUsuario;
    }

    public ControladorRecetas getControladorRecetas() {
        return controladorRecetas;
    }

    public ControladorGUI getControladorGUI() {
        return controladorGUI;
    }
}