package controlador;

import modelo.Contenido;
import persistencia.ConexionDB;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class ControlFiltrarContenido {

    public List<Contenido> filtrarContenido(String materia, String anio, String nombre) {
        List<Contenido> lista = new ArrayList<>();
        StringBuilder sql = new StringBuilder("SELECT * FROM contenido WHERE 1=1");

        if (!materia.equals("Todas")) sql.append(" AND materia = ?");
        if (!anio.isEmpty()) sql.append(" AND anio = ?");
        if (!nombre.isEmpty()) sql.append(" AND titulo LIKE ?");

        try (Connection con = ConexionDB.obtenerConexion()) {
            PreparedStatement stmt = con.prepareStatement(sql.toString());
            int i = 1;
            if (!materia.equals("Todas")) stmt.setString(i++, materia);
            if (!anio.isEmpty()) stmt.setInt(i++, Integer.parseInt(anio));
            if (!nombre.isEmpty()) stmt.setString(i, "%" + nombre + "%");

            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                lista.add(new Contenido(
                        rs.getInt("id"),
                        rs.getString("titulo"),
                        rs.getString("materia"),
                        rs.getInt("anio"),
                        rs.getString("url")
                ));
            }

        } catch (Exception e) {
            System.out.println("Error al filtrar contenido: " + e.getMessage());
        }

        return lista;
    }
}
