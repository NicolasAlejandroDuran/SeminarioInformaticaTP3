package controlador;

import modelo.Comentario;
import persistencia.ConexionDB;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ControlComentarContenido {

    public List<String> obtenerComentariosPorContenido(int contenidoId) {
        List<String> comentarios = new ArrayList<>();
        String sql = "SELECT comentario FROM comentario WHERE contenido_id = ? ORDER BY fecha DESC";

        try (Connection con = ConexionDB.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, contenidoId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                comentarios.add(rs.getString("comentario"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return comentarios;
    }

    public boolean agregarComentario(Comentario comentario) {
        String sql = "INSERT INTO comentario (estudiante_email, contenido_id, comentario, fecha) VALUES (?, ?, ?, ?)";

        try (Connection con = ConexionDB.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, comentario.getEstudianteEmail());
            ps.setInt(2, comentario.getContenidoId());
            ps.setString(3, comentario.getComentario());
            ps.setTimestamp(4, Timestamp.valueOf(comentario.getFecha()));

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
