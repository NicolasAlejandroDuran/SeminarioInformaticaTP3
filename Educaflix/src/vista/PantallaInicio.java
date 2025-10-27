package vista;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class PantallaInicio extends JFrame {

    private JButton botonIniciarSesion;
    private JButton botonCrearPerfil;

    public PantallaInicio() {
        setTitle("EDUCAFLIX - PLATAFORMA EDUCATIVA");
        setSize(500, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        initComponents();
    }

    private void initComponents() {
        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(30, 58, 95));

        JLabel titulo = new JLabel("EDUCAFLIX", SwingConstants.CENTER);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 28));
        titulo.setForeground(Color.WHITE);
        titulo.setBounds(100, 40, 300, 40);
        panel.add(titulo);

        JLabel subtitulo = new JLabel("PLATAFORMA EDUCATIVA", SwingConstants.CENTER);
        subtitulo.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        subtitulo.setForeground(Color.WHITE);
        subtitulo.setBounds(120, 80, 260, 25);
        panel.add(subtitulo);

        botonIniciarSesion = crearBoton("INICIAR SESIÓN", new Color(66, 133, 244), new Color(52, 103, 186));
        botonIniciarSesion.setBounds(160, 140, 180, 40);
        panel.add(botonIniciarSesion);

        botonCrearPerfil = crearBoton("CREAR PERFIL", new Color(0, 172, 105), new Color(0, 140, 85));
        botonCrearPerfil.setBounds(160, 200, 180, 40);
        panel.add(botonCrearPerfil);

        add(panel);
    }

    
    public void agregarAccionIniciarSesion(ActionListener listener) {
        botonIniciarSesion.addActionListener(listener);
    }

    public void agregarAccionCrearPerfil(ActionListener listener) {
        botonCrearPerfil.addActionListener(listener);
    }

   
    private JButton crearBoton(String texto, Color base, Color hover) {
        JButton boton = new JButton(texto);
        boton.setFont(new Font("Segoe UI", Font.BOLD, 15));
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

    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            PantallaInicio inicio = new PantallaInicio();

            inicio.agregarAccionIniciarSesion(e -> {
                new PantallaIniciarSesion().setVisible(true);
                inicio.dispose();
            });

            inicio.agregarAccionCrearPerfil(e -> {
                new PantallaCrearPerfil().setVisible(true);
                inicio.dispose();
            });

            inicio.setVisible(true);
        });
    }
}
