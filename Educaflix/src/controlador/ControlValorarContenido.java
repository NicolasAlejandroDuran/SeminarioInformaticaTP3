package controlador;

import persistencia.ConexionDB;
import java.sql.*;

public class ControlValorarContenido {

    public double obtenerPromedioPorContenido(int contenidoId) {
        String sql = "SELECT AVG(puntaje) AS promedio FROM valoracion WHERE contenido_id = ?";
        try (Connection con = ConexionDB.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, contenidoId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getDouble("promedio");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0.0;
    }

    public boolean agregarValoracion(String email, int contenidoId, int puntaje) {
        String sql = "INSERT INTO valoracion (estudiante_email, contenido_id, puntaje) VALUES (?, ?, ?)";
        try (Connection con = ConexionDB.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email);
            ps.setInt(2, contenidoId);
            ps.setInt(3, puntaje);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
