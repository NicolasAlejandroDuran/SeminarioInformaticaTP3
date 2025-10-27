package vista;

import javax.swing.*;
import java.awt.*;
import controlador.ControlValorarContenido;

public class PantallaValorarContenido extends JFrame {

    private JComboBox<Integer> comboPuntaje;
    private JButton botonGuardar;
    private JButton botonCancelar;
    private int contenidoId;
    private String emailUsuario;
    private ControlValorarContenido controlValoracion = new ControlValorarContenido();

    public PantallaValorarContenido(int contenidoId, String emailUsuario) {
        this.contenidoId = contenidoId;
        this.emailUsuario = emailUsuario;

        setTitle("VALORAR CONTENIDO - EDUCAFLIX");
        setSize(400, 250);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        initComponents();
    }

    private void initComponents() {
        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(24, 47, 82));
        add(panel);

        JLabel titulo = new JLabel("Seleccioná una puntuación (1-5):", SwingConstants.CENTER);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 16));
        titulo.setForeground(Color.WHITE);
        titulo.setBounds(50, 30, 300, 25);
        panel.add(titulo);

        comboPuntaje = new JComboBox<>(new Integer[]{1, 2, 3, 4, 5});
        comboPuntaje.setFont(new Font("Segoe UI", Font.BOLD, 14));
        comboPuntaje.setBounds(150, 70, 100, 30);
        panel.add(comboPuntaje);

        botonGuardar = crearBoton("GUARDAR", new Color(0, 172, 105), new Color(0, 140, 85));
        botonGuardar.setBounds(60, 140, 120, 35);
        panel.add(botonGuardar);

        botonCancelar = crearBoton("CANCELAR", new Color(220, 53, 69), new Color(190, 35, 45));
        botonCancelar.setBounds(220, 140, 120, 35);
        panel.add(botonCancelar);

        botonGuardar.addActionListener(e -> {
            int puntaje = (int) comboPuntaje.getSelectedItem();
            if (controlValoracion.agregarValoracion(emailUsuario, contenidoId, puntaje)) {
                JOptionPane.showMessageDialog(this, "Valoración guardada con éxito.");
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Error al guardar valoración.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        botonCancelar.addActionListener(e -> dispose());
    }

    private JButton crearBoton(String texto, Color base, Color hover) {
        JButton boton = new JButton(texto);
        boton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        boton.setForeground(Color.WHITE);
        boton.setBackground(base);
        boton.setFocusPainted(false);
        boton.setBorderPainted(false);
        boton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        boton.setOpaque(true);
        boton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) { boton.setBackground(hover); }
            public void mouseExited(java.awt.event.MouseEvent evt) { boton.setBackground(base); }
        });
        return boton;
    }
}
