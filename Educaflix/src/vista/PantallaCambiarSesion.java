package vista;

import javax.swing.*;
import java.awt.*;
import modelo.SesionActual;

public class PantallaCambiarSesion extends JFrame {

    private JButton botonCerrarSesion;
    private JButton botonCancelar;

    public PantallaCambiarSesion() {
        setTitle("CERRAR SESIÓN - EDUCAFLIX");
        setSize(400, 200);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        initComponents();
    }

    private void initComponents() {
        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(30, 58, 95));

        JLabel label = new JLabel("¿DESEA CERRAR SESIÓN?", SwingConstants.CENTER);
        label.setFont(new Font("Segoe UI", Font.BOLD, 16));
        label.setForeground(Color.WHITE);
        label.setBounds(60, 30, 280, 30);
        panel.add(label);

        botonCerrarSesion = crearBoton("CONFIRMAR", new Color(220, 53, 69), new Color(200, 35, 55));
        botonCerrarSesion.setBounds(60, 100, 130, 35);
        panel.add(botonCerrarSesion);

        botonCancelar = crearBoton("CANCELAR", new Color(66, 133, 244), new Color(52, 103, 186));
        botonCancelar.setBounds(210, 100, 130, 35);
        panel.add(botonCancelar);

        
        botonCerrarSesion.addActionListener(e -> {
            
            SesionActual.cerrarSesion();
            new PantallaIniciarSesion().setVisible(true);
            dispose();
        });

       
        botonCancelar.addActionListener(e -> {
            new PantallaListarContenido().setVisible(true);
            dispose();
        });

        add(panel);
    }

    private JButton crearBoton(String texto, Color base, Color hover) {
        JButton boton = new JButton(texto);
        boton.setFont(new Font("Segoe UI", Font.BOLD, 13));
        boton.setForeground(Color.WHITE);
        boton.setBackground(base);
        boton.setFocusPainted(false);
        boton.setBorderPainted(false);
        boton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        boton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) { boton.setBackground(hover); }
            public void mouseExited(java.awt.event.MouseEvent evt) { boton.setBackground(base); }
        });
        return boton;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new PantallaCambiarSesion().setVisible(true));
    }
}
