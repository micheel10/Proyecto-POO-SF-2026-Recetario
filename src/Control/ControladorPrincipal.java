package Control;

public class ControladorPrincipal {
    private ControladorUsuario controladorUsuario;
    private ControladorGUI controladorGUI;
    private ControladorEquipos controladorEquipos;

    public ControladorPrincipal() {
        controladorUsuario = new ControladorUsuario();
        controladorGUI = new ControladorGUI(this);
        controladorEquipos = new ControladorEquipos(this);
    }

    public ControladorUsuario getControladorUsuario() {
        return controladorUsuario;
    }

    public ControladorGUI getControladorGUI() {
        return controladorGUI;
    }

    public ControladorEquipos getControladorEquipos() {
        return controladorEquipos;
    }

}
