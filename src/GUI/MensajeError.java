package GUI;

import javax.swing.JOptionPane;

public interface MensajeError {
    default void mensaje(String texto) {
        JOptionPane.showMessageDialog(null, texto);
    }

}
