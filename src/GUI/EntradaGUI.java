package GUI;

import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import java.awt.event.ActionEvent;
import javax.swing.ImageIcon;
import java.awt.Image;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.AlphaComposite;
import java.awt.Color;
import java.awt.Font;
import javax.swing.JPanel;

public abstract class EntradaGUI extends JFrame implements ActionListener {
    protected JLabel bienvenida, usuario, contrasenia, sesion;
    protected JButton aceptar, cambiar;
    protected JTextField usuarioEntrada, contraseniaEntrada;
    protected Control.ControladorPrincipal controladorPrincipal;

    protected EntradaGUI(Control.ControladorPrincipal controladorPrincipal) {
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        this.controladorPrincipal = controladorPrincipal;
        VentanaUtil.configurarVentana(this);
        this.setBounds(0, 0, 400, 600);
        this.setResizable(false);
        this.setLocationRelativeTo(null);

        JPanel panelConFondo = new JPanel() {
            private ImageIcon imagenFondo = new ImageIcon(getClass().getResource("/Imagenes/fondopantallainicio.png"));
            private Image img = imagenFondo.getImage().getScaledInstance(400, 600, Image.SCALE_SMOOTH);

            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.8f));
                g2d.drawImage(img, 0, 0, this);
                g2d.dispose();
            }
        };
        panelConFondo.setLayout(null);
        setContentPane(panelConFondo);

        bienvenida = new JLabel("Bienvenido al Album de Estampillas");
        bienvenida.setBounds(0, 20, 400, 30);
        bienvenida.setHorizontalAlignment(JLabel.CENTER);
        bienvenida.setForeground(Color.WHITE);
        bienvenida.setFont(new Font("Arial", Font.BOLD, 16));
        add(bienvenida);

        ImageIcon logoIcon = new ImageIcon(getClass().getResource("/Imagenes/logoAlbum.png"));
        int iconW = logoIcon.getIconWidth();
        int iconH = logoIcon.getIconHeight();
        int maxW = 220;
        int maxH = 140;
        int newW;
        int newH;
        if (iconW > 0 && iconH > 0) {
            double ratio = Math.min((double) maxW / iconW, (double) maxH / iconH);
            newW = (int) Math.round(iconW * ratio);
            newH = (int) Math.round(iconH * ratio);
        } else {
            newW = maxW;
            newH = maxH;
        }
        Image logoImg = logoIcon.getImage().getScaledInstance(newW, newH, Image.SCALE_SMOOTH);
        JLabel logo = new JLabel(new ImageIcon(logoImg));
        logo.setBounds((400 - newW) / 2, 70, newW, newH);
        add(logo);
        usuario = new JLabel("Usuario:");
        usuario.setBounds(30, 300, 100, 30);
        usuario.setForeground(Color.WHITE);
        usuario.setFont(new Font("Arial", Font.BOLD, 14));
        add(usuario);
        contrasenia = new JLabel("Contrasenña");
        contrasenia.setBounds(30, 350, 100, 30);
        contrasenia.setForeground(Color.WHITE);
        contrasenia.setFont(new Font("Arial", Font.BOLD, 14));
        add(contrasenia);
        sesion = new JLabel();
        sesion.setBounds(0, 250, 400, 30);
        sesion.setHorizontalAlignment(JLabel.CENTER);
        sesion.setForeground(Color.WHITE);
        sesion.setFont(new Font("Arial", Font.BOLD, 14));
        add(sesion);
        usuarioEntrada = new JTextField();
        usuarioEntrada.setBounds(150, 300, 150, 30);
        add(usuarioEntrada);
        contraseniaEntrada = new JTextField();
        contraseniaEntrada.setBounds(150, 350, 150, 30);
        add(contraseniaEntrada);
        aceptar = new JButton("Aceptar");
        aceptar.setBounds(200, 400, 110, 30);
        aceptar.addActionListener(this);
        add(aceptar);
        cambiar = new JButton();
        cambiar.setBounds(30, 400, 110, 30);
        cambiar.addActionListener(this);
        add(cambiar);

    }

    public abstract void actionPerformed(ActionEvent e);

}
