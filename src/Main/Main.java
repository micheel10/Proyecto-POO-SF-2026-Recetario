package Main;

import Control.ControladorPrincipal;
import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                ControladorPrincipal controlador = new ControladorPrincipal();
                controlador.getControladorGUI().mostrarInicioSesion();
            }
        });
    }

}