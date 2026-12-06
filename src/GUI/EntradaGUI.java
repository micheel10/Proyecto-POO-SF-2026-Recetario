package GUI;

import Control.ControladorPrincipal;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

public abstract class EntradaGUI extends JFrame implements ActionListener, MensajeError {
    protected ControladorPrincipal controladorPrincipal;
    protected JPanel panel;
    protected JLabel sesion;
    protected JTextField usuarioEntrada;
    protected JPasswordField contraseniaEntrada;
    protected JButton aceptar;
    protected JButton cambiar;

    public EntradaGUI(ControladorPrincipal controladorPrincipal, String textoSesion,
            String textoAceptar, String textoCambiar) {
        this.controladorPrincipal = controladorPrincipal;
        VentanaUtil.configurarVentana(this);
        setSize(400, 600);
        setLocationRelativeTo(null);
        setResizable(false);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        panel = VentanaUtil.crearPanelConFondo("/Imagenes/fondopantallainicio.png", 0.9f);
        setContentPane(panel);

        JLabel bienvenida = etiqueta("Bienvenido al Recetario", 30, 18, 340, 34, 20);
        bienvenida.setHorizontalAlignment(SwingConstants.CENTER);
        bienvenida.setOpaque(true);
        bienvenida.setBackground(new Color(0, 0, 0, 150));
        panel.add(bienvenida);

        JLabel logo = new JLabel(VentanaUtil.iconoRecurso("/Imagenes/logoRecetario.png", 190, 190));
        logo.setBounds(105, 65, 190, 190);
        panel.add(logo);

        sesion = etiqueta(textoSesion, 30, 268, 340, 30, 17);
        sesion.setHorizontalAlignment(SwingConstants.CENTER);
        sesion.setOpaque(true);
        sesion.setBackground(new Color(110, 25, 25, 200));
        panel.add(sesion);

        JLabel lblUsuario = etiqueta(" Usuario:", 30, 320, 115, 30, 15);
        lblUsuario.setOpaque(true);
        lblUsuario.setBackground(new Color(0, 0, 0, 150));
        panel.add(lblUsuario);

        usuarioEntrada = new JTextField();
        usuarioEntrada.setBounds(150, 320, 200, 30);
        panel.add(usuarioEntrada);

        JLabel lblPass = etiqueta(" Contraseña:", 30, 370, 115, 30, 15);
        lblPass.setOpaque(true);
        lblPass.setBackground(new Color(0, 0, 0, 150));
        panel.add(lblPass);

        contraseniaEntrada = new JPasswordField();
        contraseniaEntrada.setBounds(150, 370, 200, 30);
        panel.add(contraseniaEntrada);

        cambiar = new JButton(textoCambiar);
        cambiar.setBounds(30, 430, 155, 34);
        cambiar.addActionListener(this);
        panel.add(cambiar);

        aceptar = new JButton(textoAceptar);
        aceptar.setBounds(205, 430, 145, 34);
        aceptar.addActionListener(this);
        panel.add(aceptar);

        getRootPane().setDefaultButton(aceptar);
    }

    protected JLabel etiqueta(String texto, int x, int y, int ancho, int alto, int tamano) {
        JLabel etiqueta = new JLabel(texto);
        etiqueta.setBounds(x, y, ancho, alto);
        etiqueta.setFont(new Font("Arial", Font.BOLD, tamano));
        etiqueta.setForeground(Color.WHITE);
        return etiqueta;
    }

    public void limpiarCampos() {
        usuarioEntrada.setText("");
        contraseniaEntrada.setText("");
    }

    protected String getUsuarioEscrito() {
        return usuarioEntrada.getText().trim().toLowerCase();
    }

    protected String getContraseniaEscrita() {
        return new String(contraseniaEntrada.getPassword());
    }
}