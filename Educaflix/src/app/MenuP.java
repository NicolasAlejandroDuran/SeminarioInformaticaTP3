package app;

import vista.PantallaIniciarSesion;
import vista.PantallaCrearPerfil;

import javax.swing.*;
import java.awt.*;

public class MenuP extends JFrame {

    private JButton botonIniciarSesion;
    private JButton botonCrearPerfil;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MenuP menu = new MenuP();
            menu.setVisible(true);
        });
    }

    public MenuP() {
        setTitle("EDUCAFLIX - INICIO");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500, 300);
        setLocationRelativeTo(null);
        setResizable(false);

        initComponents();
    }

    private void initComponents() {
        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(30, 58, 95));

        JLabel titulo = new JLabel("BIENVENIDO A EDUCAFLIX", SwingConstants.CENTER);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        titulo.setForeground(Color.WHITE);
        titulo.setBounds(80, 40, 340, 30);
        panel.add(titulo);

        botonIniciarSesion = crearBoton("INICIAR SESIÓN", new Color(0, 123, 255), new Color(0, 105, 217));
        botonIniciarSesion.setBounds(150, 110, 200, 40);
        panel.add(botonIniciarSesion);

        botonCrearPerfil = crearBoton("CREAR PERFIL", new Color(40, 167, 69), new Color(33, 136, 56));
        botonCrearPerfil.setBounds(150, 170, 200, 40);
        panel.add(botonCrearPerfil);

        
        botonIniciarSesion.addActionListener(e -> {
            new PantallaIniciarSesion().setVisible(true);
            dispose();
        });

        
        botonCrearPerfil.addActionListener(e -> {
            new PantallaCrearPerfil().setVisible(true);
            dispose();
        });

        add(panel);
    }

    private JButton crearBoton(String texto, Color base, Color hover) {
        JButton boton = new JButton(texto);
        boton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        boton.setForeground(Color.WHITE);
        boton.setBackground(base);
        boton.setFocusPainted(false);
        boton.setBorderPainted(false);
        boton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        boton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                boton.setBackground(hover);
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                boton.setBackground(base);
            }
        });
        return boton;
    }
}
