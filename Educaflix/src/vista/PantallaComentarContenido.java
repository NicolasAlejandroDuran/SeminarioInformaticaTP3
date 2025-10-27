package vista;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDateTime;
import controlador.ControlComentarContenido;
import modelo.Comentario;

public class PantallaComentarContenido extends JFrame {

    private JTextArea campoComentario;
    private JButton botonEnviar;
    private JButton botonCancelar;
    private int contenidoId;
    private String emailUsuario;
    private ControlComentarContenido controlComentario = new ControlComentarContenido();

    public PantallaComentarContenido(int contenidoId, String emailUsuario) {
        this.contenidoId = contenidoId;
        this.emailUsuario = emailUsuario;

        setTitle("COMENTAR CONTENIDO - EDUCAFLIX");
        setSize(500, 350);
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

        JLabel titulo = new JLabel("Escribí tu comentario:", SwingConstants.CENTER);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        titulo.setForeground(Color.WHITE);
        titulo.setBounds(100, 20, 300, 30);
        panel.add(titulo);

        campoComentario = new JTextArea();
        campoComentario.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        campoComentario.setLineWrap(true);
        campoComentario.setWrapStyleWord(true);
        campoComentario.setBackground(new Color(35, 60, 100));
        campoComentario.setForeground(Color.WHITE);
        campoComentario.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JScrollPane scroll = new JScrollPane(campoComentario);
        scroll.setBounds(50, 70, 380, 150);
        panel.add(scroll);

        botonEnviar = crearBoton("ENVIAR", new Color(0, 172, 105), new Color(0, 140, 85));
        botonEnviar.setBounds(80, 250, 150, 35);
        panel.add(botonEnviar);

        botonCancelar = crearBoton("CANCELAR", new Color(220, 53, 69), new Color(190, 35, 45));
        botonCancelar.setBounds(270, 250, 150, 35);
        panel.add(botonCancelar);

        botonEnviar.addActionListener(e -> {
            String texto = campoComentario.getText().trim();
            if (texto.isEmpty()) {
                JOptionPane.showMessageDialog(this, "El comentario no puede estar vacío.", "Aviso", JOptionPane.WARNING_MESSAGE);
                return;
            }

           
            Comentario comentario = new Comentario(emailUsuario, contenidoId, texto, LocalDateTime.now());
            if (controlComentario.agregarComentario(comentario)) {
                JOptionPane.showMessageDialog(this, "Comentario agregado con éxito.");
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Error al guardar comentario.", "Error", JOptionPane.ERROR_MESSAGE);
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
