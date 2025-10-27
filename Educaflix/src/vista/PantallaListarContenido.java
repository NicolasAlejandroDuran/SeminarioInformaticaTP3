package vista;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.sql.*;
import java.util.List;
import persistencia.ConexionDB;
import modelo.SesionActual;

public class PantallaListarContenido extends JFrame {

    private JTable tablaContenidos;
    private JButton botonFiltrar;
    private JButton botonReproducir;
    private JButton botonCerrarSesion;
    private DefaultTableModel modeloTabla;

    public PantallaListarContenido() {
        setTitle("LISTADO DE CONTENIDOS - EDUCAFLIX");
        setSize(750, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        initComponents();
        cargarContenidosDesdeBD();
    }

    
    private void initComponents() {
        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(24, 47, 82));
        add(panel);

        JLabel titulo = new JLabel("LISTADO DE CONTENIDOS", SwingConstants.CENTER);
        titulo.setFont(new Font("Segoe UI Semibold", Font.BOLD, 22));
        titulo.setForeground(Color.WHITE);
        titulo.setBounds(0, 20, getWidth(), 30);
        panel.add(titulo);

        modeloTabla = new DefaultTableModel();
        modeloTabla.addColumn("ID");
        modeloTabla.addColumn("Materia");
        modeloTabla.addColumn("Título");
        modeloTabla.addColumn("Año");

        tablaContenidos = new JTable(modeloTabla);
        tablaContenidos.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        tablaContenidos.setRowHeight(28);
        tablaContenidos.setSelectionBackground(new Color(0, 153, 102));
        tablaContenidos.setSelectionForeground(Color.WHITE);
        tablaContenidos.setGridColor(new Color(220, 220, 220));
        tablaContenidos.setBackground(Color.WHITE);

        JTableHeader header = tablaContenidos.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 14));
        header.setBackground(new Color(30, 58, 95));
        header.setForeground(Color.WHITE);

        JScrollPane scroll = new JScrollPane(tablaContenidos);
        scroll.setBounds(70, 70, 600, 270);
        panel.add(scroll);

        
        TableColumnModel columnModel = tablaContenidos.getColumnModel();
        columnModel.removeColumn(columnModel.getColumn(0));

       
        botonFiltrar = crearBoton("FILTRAR", new Color(255, 193, 7), new Color(230, 160, 0));
        botonFiltrar.setBounds(90, 380, 150, 40);
        panel.add(botonFiltrar);

        botonReproducir = crearBoton("REPRODUCIR", new Color(0, 172, 105), new Color(0, 140, 85));
        botonReproducir.setBounds(300, 380, 150, 40);
        panel.add(botonReproducir);

        botonCerrarSesion = crearBoton("CERRAR SESIÓN", new Color(220, 53, 69), new Color(190, 35, 45));
        botonCerrarSesion.setBounds(510, 380, 150, 40);
        panel.add(botonCerrarSesion);

        
        botonReproducir.addActionListener(e -> reproducirContenido());
        botonFiltrar.addActionListener(e -> abrirPantallaFiltros());
        botonCerrarSesion.addActionListener(e -> {
            new PantallaCambiarSesion().setVisible(true);
            dispose();
        });
    }

   
    private void cargarContenidosDesdeBD() {
        modeloTabla.setRowCount(0);
        String sql = "SELECT * FROM contenido ORDER BY id";

        try (Connection con = ConexionDB.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                modeloTabla.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getString("materia"),
                        rs.getString("titulo"),
                        rs.getInt("anio")
                });
            }

        } catch (SQLException e) {
            mostrarDialogoModerno("ERROR", "Error al cargar contenidos desde la base de datos.", new Color(220, 53, 69));
            e.printStackTrace();
        }
    }

    
    private void abrirPantallaFiltros() {
        PantallaFiltrarContenido filtro = new PantallaFiltrarContenido();

        filtro.agregarAccionAplicarFiltros(ev -> {
            List<String> materias = filtro.obtenerMateriasSeleccionadas();

            if (materias.isEmpty()) {
                cargarContenidosDesdeBD();
                filtro.dispose();
                return;
            }

            StringBuilder sql = new StringBuilder("SELECT * FROM contenido WHERE materia IN (");
            for (int i = 0; i < materias.size(); i++) {
                sql.append("'").append(materias.get(i)).append("'");
                if (i < materias.size() - 1) sql.append(", ");
            }
            sql.append(") ORDER BY id;");

            modeloTabla.setRowCount(0);

            try (Connection con = ConexionDB.obtenerConexion();
                 PreparedStatement ps = con.prepareStatement(sql.toString());
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    modeloTabla.addRow(new Object[]{
                            rs.getInt("id"),
                            rs.getString("materia"),
                            rs.getString("titulo"),
                            rs.getInt("anio")
                    });
                }

            } catch (Exception ex) {
                ex.printStackTrace();
            }

            filtro.dispose();
        });

        filtro.setVisible(true);
    }

    
    private void reproducirContenido() {
        int fila = tablaContenidos.getSelectedRow();
        if (fila == -1) {
            mostrarDialogoModerno("ATENCIÓN", "Seleccioná un contenido para reproducir.", new Color(255, 193, 7));
            return;
        }

        int idReal = Integer.parseInt(modeloTabla.getValueAt(fila, 0).toString());
        String titulo = modeloTabla.getValueAt(fila, 2).toString();
        String url = obtenerUrlDesdeBD(idReal);

        
        String emailUsuario = SesionActual.getEmailUsuario();

        if (emailUsuario == null || emailUsuario.isBlank()) {
            mostrarDialogoModerno("ERROR", "No hay usuario logueado actualmente.", new Color(220, 53, 69));
            return;
        }

       
        PantallaReproducirContenido reproducir = new PantallaReproducirContenido(idReal, emailUsuario);
        reproducir.setTituloVideo(titulo);
        reproducir.setDescripcion("Este es el contenido educativo de: " + titulo);
        reproducir.setUrlVideo(url);
        reproducir.setVisible(true);
    }

   
    private String obtenerUrlDesdeBD(int idContenido) {
        String url = "";
        String sql = "SELECT url FROM contenido WHERE id = ?";

        try (Connection con = ConexionDB.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idContenido);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) url = rs.getString("url");
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return url;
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

    
    private JButton crearBoton(String texto, Color base, Color hover) {
        JButton boton = new JButton(texto);
        boton.setFont(new Font("Segoe UI", Font.BOLD, 15));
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

   
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new PantallaListarContenido().setVisible(true));
    }
}
