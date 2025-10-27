package persistencia;

import java.sql.*;
import java.util.*;

public class ContenidoDAO {

    public List<String[]> obtenerTodos() {
        List<String[]> lista = new ArrayList<>();

        String sql = "SELECT * FROM contenido ORDER BY id";
        try (Connection con = ConexionDB.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                String[] fila = {
                        String.valueOf(rs.getInt("id")),
                        rs.getString("titulo"),
                        rs.getString("materia"),
                        String.valueOf(rs.getInt("anio"))
                };
                lista.add(fila);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }

    public String obtenerUrlPorId(int id) {
        String url = null;
        String sql = "SELECT url FROM contenido WHERE id = ?";
        try (Connection con = ConexionDB.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) url = rs.getString("url");
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return url;
    }

    public String obtenerTituloPorId(int id) {
        String titulo = null;
        String sql = "SELECT titulo FROM contenido WHERE id = ?";
        try (Connection con = ConexionDB.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) titulo = rs.getString("titulo");
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return titulo;
    }
}
