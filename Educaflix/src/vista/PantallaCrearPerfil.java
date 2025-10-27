package vista;

import javax.swing.*;
import java.awt.*;
import controlador.ControlCrearPerfil;
import modelo.Perfil;
import modelo.SesionActual;

public class PantallaCrearPerfil extends JFrame {

    private JTextField campoEmail;
    private JPasswordField campoPassword;
    private JTextField campoNombre;
    private JTextField campoApellido;
    private JButton botonRegistrar;
    private JButton botonVolver;
    private ControlCrearPerfil control = new ControlCrearPerfil();

    public PantallaCrearPerfil() {
        setTitle("CREAR PERFIL - EDUCAFLIX");
        setSize(450, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        initComponents();
    }

    private void initComponents() {
        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(30, 58, 95)); 

        
        JLabel lblTitulo = new JLabel("CREAR NUEVO PERFIL", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lblTitulo.setForeground(Color.WHITE);
        lblTitulo.setBounds(70, 25, 300, 30);
        panel.add(lblTitulo);

        
        JLabel lblEmail = new JLabel("EMAIL:");
        lblEmail.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblEmail.setForeground(Color.WHITE);
        lblEmail.setBounds(60, 90, 100, 25);
        panel.add(lblEmail);

        campoEmail = new JTextField();
        campoEmail.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        campoEmail.setBounds(160, 90, 220, 25);
        panel.add(campoEmail);

        
        JLabel lblPassword = new JLabel("CONTRASEÑA:");
        lblPassword.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblPassword.setForeground(Color.WHITE);
        lblPassword.setBounds(60, 130, 100, 25);
        panel.add(lblPassword);

        campoPassword = new JPasswordField();
        campoPassword.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        campoPassword.setBounds(160, 130, 220, 25);
        panel.add(campoPassword);

        
        JLabel lblNombre = new JLabel("NOMBRE:");
        lblNombre.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblNombre.setForeground(Color.WHITE);
        lblNombre.setBounds(60, 170, 100, 25);
        panel.add(lblNombre);

        campoNombre = new JTextField();
        campoNombre.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        campoNombre.setBounds(160, 170, 220, 25);
        panel.add(campoNombre);

        
        JLabel lblApellido = new JLabel("APELLIDO:");
        lblApellido.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblApellido.setForeground(Color.WHITE);
        lblApellido.setBounds(60, 210, 100, 25);
        panel.add(lblApellido);

        campoApellido = new JTextField();
        campoApellido.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        campoApellido.setBounds(160, 210, 220, 25);
        panel.add(campoApellido);

        
        botonRegistrar = crearBoton("REGISTRAR", new Color(66, 133, 244), new Color(52, 103, 186));
        botonRegistrar.setBounds(80, 280, 130, 35);
        panel.add(botonRegistrar);

        botonVolver = crearBoton("VOLVER", new Color(220, 53, 69), new Color(200, 35, 50));
        botonVolver.setBounds(230, 280, 130, 35);
        panel.add(botonVolver);

        add(panel);

        
        botonRegistrar.addActionListener(e -> {
            String email = campoEmail.getText().trim();
            String password = new String(campoPassword.getPassword()).trim();
            String nombre = campoNombre.getText().trim();
            String apellido = campoApellido.getText().trim();

            if (email.isEmpty() || password.isEmpty() || nombre.isEmpty() || apellido.isEmpty()) {
                mostrarMensaje("Por favor completá todos los campos.", "AVISO", new Color(255, 193, 7));
                return;
            }

            Perfil nuevo = new Perfil(email, password, nombre, apellido);

            if (control.registrarPerfil(nuevo)) {
                
                SesionActual.iniciarSesion(email);

                mostrarMensaje("¡Bienvenido, " + nombre + "!", "REGISTRO EXITOSO", new Color(40, 167, 69));

                
                new PantallaListarContenido().setVisible(true);
                dispose();
            } else {
                mostrarMensaje("Ese email ya está registrado.", "ERROR", new Color(220, 53, 69));
            }
        });

       
        botonVolver.addActionListener(e -> {
            new PantallaIniciarSesion().setVisible(true);
            dispose();
        });
    }

    

    private JButton crearBoton(String texto, Color colorBase, Color colorHover) {
        JButton boton = new JButton(texto);
        boton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        boton.setForeground(Color.WHITE);
        boton.setBackground(colorBase);
        boton.setFocusPainted(false);
        boton.setBorderPainted(false);
        boton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        boton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) { boton.setBackground(colorHover); }
            public void mouseExited(java.awt.event.MouseEvent evt) { boton.setBackground(colorBase); }
        });
        return boton;
    }

    

    private void mostrarMensaje(String mensaje, String titulo, Color colorFondo) {
        JDialog dialog = new JDialog(this, titulo, true);
        dialog.setSize(400, 160);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new BorderLayout());
        dialog.setResizable(false);

        JPanel barra = new JPanel();
        barra.setBackground(colorFondo.darker());
        barra.setPreferredSize(new Dimension(dialog.getWidth(), 8));
        dialog.add(barra, BorderLayout.NORTH);

        JPanel panelCentral = new JPanel();
        panelCentral.setBackground(colorFondo);
        panelCentral.setLayout(new BorderLayout(10, 10));

        JLabel labelMensaje = new JLabel(mensaje, SwingConstants.CENTER);
        labelMensaje.setFont(new Font("Segoe UI", Font.BOLD, 14));
        labelMensaje.setForeground(Color.WHITE);
        panelCentral.add(labelMensaje, BorderLayout.CENTER);

        JButton botonOk = new JButton("OK");
        botonOk.setFont(new Font("Segoe UI", Font.BOLD, 13));
        botonOk.setForeground(colorFondo);
        botonOk.setBackground(Color.WHITE);
        botonOk.setFocusPainted(false);
        botonOk.setBorder(BorderFactory.createEmptyBorder(6, 15, 6, 15));
        botonOk.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        JPanel panelBoton = new JPanel();
        panelBoton.setBackground(colorFondo);
        panelBoton.add(botonOk);
        panelCentral.add(panelBoton, BorderLayout.SOUTH);

        botonOk.addActionListener(e -> dialog.dispose());

        dialog.add(panelCentral, BorderLayout.CENTER);
        dialog.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new PantallaCrearPerfil().setVisible(true));
    }
}
