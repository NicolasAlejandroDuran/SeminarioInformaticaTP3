package vista;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

public class PantallaFiltrarContenido extends JFrame {

    private JCheckBox checkMatematica, checkFisica, checkIngles;
    private JButton botonAplicarFiltros;

    public PantallaFiltrarContenido() {
        setTitle("FILTRAR CONTENIDOS - EDUCAFLIX");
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

        JLabel labelMateria = new JLabel("Filtrar por Materia:");
        labelMateria.setFont(new Font("Segoe UI", Font.BOLD, 16));
        labelMateria.setForeground(Color.WHITE);
        labelMateria.setBounds(50, 30, 250, 25);
        panel.add(labelMateria);

        checkMatematica = crearCheck("Matemática", 70, 65);
        checkFisica = crearCheck("Física", 70, 95);
        checkIngles = crearCheck("Inglés", 70, 125);

        panel.add(checkMatematica);
        panel.add(checkFisica);
        panel.add(checkIngles);

        botonAplicarFiltros = crearBoton("APLICAR FILTROS", new Color(0, 172, 105), new Color(0, 140, 85));
        botonAplicarFiltros.setBounds(110, 170, 180, 40);
        panel.add(botonAplicarFiltros);

        add(panel);
    }

    private JCheckBox crearCheck(String texto, int x, int y) {
        JCheckBox check = new JCheckBox(texto);
        check.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        check.setForeground(Color.WHITE);
        check.setBackground(new Color(24, 47, 82));
        check.setBounds(x, y, 150, 25);
        check.setFocusPainted(false);
        return check;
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

    public List<String> obtenerMateriasSeleccionadas() {
        List<String> seleccionadas = new ArrayList<>();
        if (checkMatematica.isSelected()) seleccionadas.add("Matemática");
        if (checkFisica.isSelected()) seleccionadas.add("Física");
        if (checkIngles.isSelected()) seleccionadas.add("Inglés");
        return seleccionadas;
    }

    public void agregarAccionAplicarFiltros(ActionListener listener) {
        botonAplicarFiltros.addActionListener(listener);
    }
}
