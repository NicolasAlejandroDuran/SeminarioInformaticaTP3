package vista;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.net.URI;
import java.util.List;
import controlador.ControlComentarContenido;
import controlador.ControlValorarContenido;

public class PantallaReproducirContenido extends JFrame {

    private JLabel etiquetaTitulo;
    private JLabel etiquetaDescripcion;
    private JLabel etiquetaPuntaje;
    private JTextArea areaComentarios;
    private JButton botonVerVideo;
    private JButton botonValorar;
    private JButton botonComentar;
    private JButton botonVolver;
    private String urlVideo;
    private int contenidoId;
    private String emailUsuario;

   
    private ControlComentarContenido controlComentario = new ControlComentarContenido();
    private ControlValorarContenido controlValoracion = new ControlValorarContenido();

    public PantallaReproducirContenido(int contenidoId, String emailUsuario) {
        this.contenidoId = contenidoId;
        this.emailUsuario = emailUsuario;

        setTitle("REPRODUCIR CONTENIDO - EDUCAFLIX");
        setSize(750, 550);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        initComponents();
        cargarDatos();
    }

    private void initComponents() {
        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(24, 47, 82));
        add(panel);

        
        etiquetaTitulo = new JLabel("Título del video", SwingConstants.CENTER);
        etiquetaTitulo.setFont(new Font("Segoe UI Semibold", Font.BOLD, 22));
        etiquetaTitulo.setForeground(Color.WHITE);
        etiquetaTitulo.setBounds(50, 20, 650, 30);
        panel.add(etiquetaTitulo);

       
        etiquetaDescripcion = new JLabel("Descripción del contenido educativo", SwingConstants.CENTER);
        etiquetaDescripcion.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        etiquetaDescripcion.setForeground(Color.LIGHT_GRAY);
        etiquetaDescripcion.setBounds(50, 55, 650, 25);
        panel.add(etiquetaDescripcion);

        
        etiquetaPuntaje = new JLabel("Puntaje promedio: -", SwingConstants.CENTER);
        etiquetaPuntaje.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        etiquetaPuntaje.setForeground(new Color(180, 220, 255));
        etiquetaPuntaje.setBounds(50, 85, 650, 25);
        panel.add(etiquetaPuntaje);

        
        JLabel etiquetaComentarios = new JLabel("Comentarios de estudiantes:");
        etiquetaComentarios.setFont(new Font("Segoe UI", Font.BOLD, 16));
        etiquetaComentarios.setForeground(Color.WHITE);
        etiquetaComentarios.setBounds(60, 120, 400, 25);
        panel.add(etiquetaComentarios);

        areaComentarios = new JTextArea();
        areaComentarios.setEditable(false);
        areaComentarios.setLineWrap(true);
        areaComentarios.setWrapStyleWord(true);
        areaComentarios.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        areaComentarios.setForeground(Color.WHITE);
        areaComentarios.setBackground(new Color(35, 60, 100));
        areaComentarios.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JScrollPane scroll = new JScrollPane(areaComentarios);
        scroll.setBounds(60, 150, 630, 250);
        scroll.setBorder(BorderFactory.createLineBorder(new Color(70, 100, 150)));
        panel.add(scroll);

        
        botonVerVideo = crearBoton("VER VIDEO", new Color(0, 172, 105), new Color(0, 140, 85));
        botonVerVideo.setBounds(300, 420, 150, 40);
        panel.add(botonVerVideo);

        botonValorar = crearBoton("VALORAR", new Color(255, 193, 7), new Color(230, 160, 0));
        botonValorar.setBounds(160, 480, 150, 40);
        panel.add(botonValorar);

        botonComentar = crearBoton("COMENTAR", new Color(66, 133, 244), new Color(52, 103, 186));
        botonComentar.setBounds(440, 480, 150, 40);
        panel.add(botonComentar);

        botonVolver = crearBoton("VOLVER", new Color(220, 53, 69), new Color(190, 35, 45));
        botonVolver.setBounds(600, 20, 100, 30);
        panel.add(botonVolver);

       
        botonVerVideo.addActionListener(e -> abrirVideo());

        botonValorar.addActionListener(e -> {
            new PantallaValorarContenido(contenidoId, emailUsuario).setVisible(true);
        });

        botonComentar.addActionListener(e -> {
            new PantallaComentarContenido(contenidoId, emailUsuario).setVisible(true);
        });

        botonVolver.addActionListener(e -> {
            new PantallaListarContenido().setVisible(true);
            dispose();
        });
    }

    
    private void cargarDatos() {
        List<String> comentarios = controlComentario.obtenerComentariosPorContenido(contenidoId);
        setComentarios(comentarios);

        double promedio = controlValoracion.obtenerPromedioPorContenido(contenidoId);
        setPuntajePromedio(promedio);
    }

    
    public void setTituloVideo(String titulo) {
        etiquetaTitulo.setText(titulo);
    }

    public void setDescripcion(String descripcion) {
        etiquetaDescripcion.setText(descripcion);
    }

    public void setUrlVideo(String url) {
        this.urlVideo = url;
    }

    public void setComentarios(List<String> comentarios) {
        StringBuilder texto = new StringBuilder();
        if (comentarios.isEmpty()) {
            texto.append("No hay comentarios todavía.");
        } else {
            for (String c : comentarios) {
                texto.append("• ").append(c).append("\n");
            }
        }
        areaComentarios.setText(texto.toString());
    }

    public void setPuntajePromedio(double puntaje) {
        if (puntaje == 0.0) {
            etiquetaPuntaje.setText("Puntaje promedio: -");
        } else {
            etiquetaPuntaje.setText("Puntaje promedio: " + String.format("%.1f", puntaje));
        }
    }

    
    private void abrirVideo() {
        try {
            if (urlVideo != null && !urlVideo.isBlank()) {
                Desktop.getDesktop().browse(new URI(urlVideo));
            } else {
                mostrarDialogoModerno("ATENCIÓN", "No se encontró una URL válida para este contenido.", new Color(255, 193, 7));
            }
        } catch (Exception ex) {
            mostrarDialogoModerno("ERROR", "No se pudo abrir el video.", new Color(220, 53, 69));
        }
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
        boton.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));

        boton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) { boton.setBackground(hover); }
            public void mouseExited(java.awt.event.MouseEvent evt) { boton.setBackground(base); }
        });
        return boton;
    }

    
    private void mostrarDialogoModerno(String titulo, String mensaje, Color colorEncabezado) {
        JDialog dialogo = new JDialog(this, true);
        dialogo.setUndecorated(true);
        dialogo.setSize(400, 180);
        dialogo.setLocationRelativeTo(this);
        dialogo.getContentPane().setLayout(null);
        dialogo.getContentPane().setBackground(new Color(24, 47, 82));

        JPanel header = new JPanel();
        header.setBackground(colorEncabezado);
        header.setBounds(0, 0, 400, 10);
        dialogo.add(header);

        JLabel lblTitulo = new JLabel(titulo, SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTitulo.setForeground(Color.WHITE);
        lblTitulo.setBounds(0, 25, 400, 30);
        dialogo.add(lblTitulo);

        JLabel lblMensaje = new JLabel("<html><center>" + mensaje + "</center></html>", SwingConstants.CENTER);
        lblMensaje.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        lblMensaje.setForeground(Color.WHITE);
        lblMensaje.setBounds(30, 60, 340, 40);
        dialogo.add(lblMensaje);

        JButton botonOk = new JButton("OK");
        botonOk.setFont(new Font("Segoe UI", Font.BOLD, 14));
        botonOk.setBackground(new Color(0, 172, 105));
        botonOk.setForeground(Color.WHITE);
        botonOk.setFocusPainted(false);
        botonOk.setBorderPainted(false);
        botonOk.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        botonOk.setBounds(155, 120, 90, 35);

        botonOk.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) { botonOk.setBackground(new Color(0, 140, 85)); }
            public void mouseExited(java.awt.event.MouseEvent evt) { botonOk.setBackground(new Color(0, 172, 105)); }
        });

        botonOk.addActionListener(e -> dialogo.dispose());
        dialogo.add(botonOk);

        dialogo.setVisible(true);
    }
}
