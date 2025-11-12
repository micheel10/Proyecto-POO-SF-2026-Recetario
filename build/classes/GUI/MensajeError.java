package GUI;

import javax.swing.JOptionPane;
import javax.swing.JFrame;

public interface MensajeError {
    default void mensaje(String texto) {
        JOptionPane.showMessageDialog((JFrame) this, texto, "Mensaje", JOptionPane.INFORMATION_MESSAGE);
    }

}
