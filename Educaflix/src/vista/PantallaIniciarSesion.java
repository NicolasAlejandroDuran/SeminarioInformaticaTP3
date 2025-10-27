package vista;

import javax.swing.*;
import java.awt.*;
import controlador.ControlCrearPerfil;
import modelo.Perfil;
import modelo.Persona;
import modelo.SesionActual;

public class PantallaIniciarSesion extends JFrame {

    private JTextField campoEmail;
    private JPasswordField campoPassword;
    private JButton botonIniciar;
    private JButton botonCrearCuenta;
    private ControlCrearPerfil control = new ControlCrearPerfil();

    public PantallaIniciarSesion() {
        setTitle("INICIAR SESIÓN - EDUCAFLIX");
        setSize(470, 340);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        initComponents();
    }

    private void initComponents() {
        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(30, 58, 95));
        add(panel);

        
        JLabel lblTitulo = new JLabel("INICIAR SESIÓN", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblTitulo.setForeground(Color.WHITE);
        lblTitulo.setBounds(100, 25, 270, 30);
        panel.add(lblTitulo);

        
        JLabel lblEmail = new JLabel("EMAIL:");
        lblEmail.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        lblEmail.setForeground(Color.WHITE);
        lblEmail.setBounds(60, 90, 100, 25);
        panel.add(lblEmail);

        campoEmail = new JTextField();
        campoEmail.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        campoEmail.setBounds(160, 90, 230, 30);
        panel.add(campoEmail);

       
        JLabel lblPassword = new JLabel("CONTRASEÑA:");
        lblPassword.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        lblPassword.setForeground(Color.WHITE);
        lblPassword.setBounds(60, 140, 120, 25);
        panel.add(lblPassword);

        campoPassword = new JPasswordField();
        campoPassword.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        campoPassword.setBounds(160, 140, 230, 30);
        panel.add(campoPassword);

        
        botonIniciar = crearBoton("INICIAR SESIÓN", new Color(66, 133, 244), new Color(52, 103, 186));
        botonIniciar.setBounds(80, 220, 150, 40);
        panel.add(botonIniciar);

        botonCrearCuenta = crearBoton("CREAR CUENTA", new Color(0, 172, 105), new Color(0, 140, 85));
        botonCrearCuenta.setBounds(250, 220, 150, 40);
        panel.add(botonCrearCuenta);

        
        botonIniciar.addActionListener(e -> {
            String email = campoEmail.getText().trim();
            String password = new String(campoPassword.getPassword()).trim();

            if (email.isEmpty() || password.isEmpty()) {
                mostrarMensaje("Por favor completá todos los campos.", new Color(255, 193, 7));
                return;
            }

            Perfil perfil = control.iniciarSesion(email, password);

            if (perfil != null) {
                
                Persona persona = perfil;

                
                SesionActual.iniciarSesion(perfil.getEmail());

                
                mostrarMensaje("Bienvenido/a " + persona.getNombre(), new Color(0, 172, 105));

                
                new PantallaListarContenido().setVisible(true);
                dispose();
            } else {
                mostrarMensaje("Credenciales incorrectas.", new Color(220, 53, 69));
            }
        });

        
        botonCrearCuenta.addActionListener(e -> {
            new PantallaCrearPerfil().setVisible(true);
            dispose();
        });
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
            public void mouseEntered(java.awt.event.MouseEvent evt) { boton.setBackground(hover); }
            public void mouseExited(java.awt.event.MouseEvent evt) { boton.setBackground(base); }
        });
        return boton;
    }

    private void mostrarMensaje(String mensaje, Color color) {
        JDialog dialog = new JDialog(this, "Mensaje", true);
        dialog.setSize(350, 150);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(null);
        dialog.getContentPane().setBackground(new Color(30, 58, 95));

        JLabel lbl = new JLabel("<html><center>" + mensaje + "</center></html>", SwingConstants.CENTER);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 15));
        lbl.setForeground(color);
        lbl.setBounds(30, 25, 280, 30);
        dialog.add(lbl);

        JButton ok = new JButton("OK");
        ok.setFont(new Font("Segoe UI", Font.BOLD, 13));
        ok.setBackground(color);
        ok.setForeground(Color.WHITE);
        ok.setBounds(130, 75, 80, 30);
        ok.addActionListener(ev -> dialog.dispose());
        dialog.add(ok);

        dialog.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new PantallaIniciarSesion().setVisible(true));
    }
}
