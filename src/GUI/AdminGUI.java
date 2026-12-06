package GUI;

import Control.ControladorPrincipal;
import Control.Receta;
import Control.Usuario;
import Control.ValidacionException;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSeparator;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

public class AdminGUI extends JFrame implements ActionListener, MensajeError {
    private static final Color COLOR_TEXTO = new Color(110, 25, 25);

    private ControladorPrincipal controladorPrincipal;
    private Usuario usuarioAdmin;
    private JLabel contador;
    private JTextField claveEntrada;
    private JButton anadir, consultar, modificar, eliminar, verRecetario, cerrarSesion;

    public AdminGUI(ControladorPrincipal controladorPrincipal, Usuario usuarioAdmin) {
        this.controladorPrincipal = controladorPrincipal;
        this.usuarioAdmin = usuarioAdmin;
        VentanaUtil.configurarVentana(this);
        setSize(440, 600);
        setLocationRelativeTo(null);
        setResizable(false);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel panel = VentanaUtil.crearPanelConFondo("/Imagenes/fondoajustesAdmin.png", 0.9f);
        setContentPane(panel);

        JPanel tarjeta = new JPanel(null);
        tarjeta.setBounds(20, 15, 400, 540);
        tarjeta.setBackground(new Color(255, 252, 245, 225));
        tarjeta.setBorder(BorderFactory.createLineBorder(COLOR_TEXTO, 2));
        panel.add(tarjeta);

        JLabel titulo = etiqueta("Panel de administración", 0, 15, 400, 30, 22);
        titulo.setHorizontalAlignment(SwingConstants.CENTER);
        tarjeta.add(titulo);

        JLabel saludo = etiqueta("Administrador: " + usuarioAdmin.getNombreUsuario(), 0, 47, 400, 22, 14);
        saludo.setHorizontalAlignment(SwingConstants.CENTER);
        tarjeta.add(saludo);

        contador = etiqueta("", 0, 71, 400, 22, 13);
        contador.setHorizontalAlignment(SwingConstants.CENTER);
        tarjeta.add(contador);

        // --- Sección 1: nueva receta ---
        tarjeta.add(etiqueta("Nueva receta", 20, 108, 360, 24, 16));
        anadir = boton("Añadir receta", 20, 136, 360, 38);
        tarjeta.add(anadir);

        // --- Sección 2: por clave ---
        tarjeta.add(separador(20, 196));
        tarjeta.add(etiqueta("Consultar, modificar o eliminar", 20, 210, 360, 24, 16));
        tarjeta.add(etiqueta("Clave de la receta:", 20, 244, 150, 28, 14));
        claveEntrada = new JTextField();
        claveEntrada.setBounds(175, 244, 205, 28);
        claveEntrada.setToolTipText("Ejemplo: DES-01");
        tarjeta.add(claveEntrada);

        consultar = boton("Consultar", 20, 286, 114, 36);
        modificar = boton("Modificar", 143, 286, 114, 36);
        eliminar = boton("Eliminar", 266, 286, 114, 36);
        tarjeta.add(consultar);
        tarjeta.add(modificar);
        tarjeta.add(eliminar);

        // --- Sección 3: recetario ---
        tarjeta.add(separador(20, 348));
        tarjeta.add(etiqueta("Recetario", 20, 364, 360, 24, 16));
        verRecetario = boton("Ver recetario", 20, 392, 360, 38);
        tarjeta.add(verRecetario);

        cerrarSesion = boton("Cerrar sesión", 20, 482, 360, 36);
        tarjeta.add(cerrarSesion);
    }

    private JLabel etiqueta(String texto, int x, int y, int ancho, int alto, int tamano) {
        JLabel etiqueta = new JLabel(texto);
        etiqueta.setBounds(x, y, ancho, alto);
        etiqueta.setFont(new Font("Arial", Font.BOLD, tamano));
        etiqueta.setForeground(COLOR_TEXTO);
        return etiqueta;
    }

    private JButton boton(String texto, int x, int y, int ancho, int alto) {
        JButton boton = new JButton(texto);
        boton.setBounds(x, y, ancho, alto);
        boton.addActionListener(this);
        return boton;
    }

    private JSeparator separador(int x, int y) {
        JSeparator separador = new JSeparator();
        separador.setBounds(x, y, 360, 2);
        separador.setForeground(COLOR_TEXTO);
        return separador;
    }

    @Override
    public void setVisible(boolean visible) {
        if (visible) {
            contador.setText("Recetas registradas: " + controladorPrincipal.getControladorRecetas().getCantidadRecetas());
        }
        super.setVisible(visible);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object origen = e.getSource();
        if (origen == anadir) {
            controladorPrincipal.getControladorGUI().mostrarFormularioReceta(null);
        } else if (origen == consultar) {
            Receta receta = buscarRecetaEscrita();
            if (receta != null) {
                controladorPrincipal.getControladorGUI().mostrarReceta(receta);
            }
        } else if (origen == modificar) {
            Receta receta = buscarRecetaEscrita();
            if (receta != null) {
                controladorPrincipal.getControladorGUI().mostrarFormularioReceta(receta);
            }
        } else if (origen == eliminar) {
            eliminarRecetaEscrita();
        } else if (origen == verRecetario) {
            controladorPrincipal.getControladorGUI().ocultarAdminPanel();
            controladorPrincipal.getControladorGUI().mostrarRecetario(usuarioAdmin);
        } else if (origen == cerrarSesion) {
            controladorPrincipal.getControladorGUI().cerrarSesion();
        }
    }

    private Receta buscarRecetaEscrita() {
        String clave = claveEntrada.getText().trim();
        if (clave.isEmpty()) {
            mensaje(this, "Escribe la clave de la receta (ejemplo: DES-01).");
            return null;
        }
        Receta receta = controladorPrincipal.getControladorRecetas().buscarPorClave(clave);
        if (receta == null) {
            mensaje(this, "No existe ninguna receta con la clave \"" + clave + "\".");
        }
        return receta;
    }

    private void eliminarRecetaEscrita() {
        Receta receta = buscarRecetaEscrita();
        if (receta == null) {
            return;
        }
        if (!confirmar(this, "¿Eliminar la receta " + receta.getClave() + " - " + receta.getNombre()
                + "?\nSe borrarán sus datos, su imagen y su PDF.")) {
            return;
        }
        try {
            controladorPrincipal.getControladorRecetas().eliminarReceta(receta.getClave());
            claveEntrada.setText("");
            setVisible(true);
            controladorPrincipal.getControladorGUI().recargarRecetario();
            informacion(this, "Receta eliminada.");
        } catch (ValidacionException ex) {
            mensaje(this, ex.getMessage());
        }
    }
}