package persistencia;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Timestamp;
import modelo.Comentario;

public class ComentarioDAO {

    private Connection conexion;

    public ComentarioDAO(Connection conexion) {
        this.conexion = conexion;
    }

    public boolean guardarComentario(Comentario comentario) {
        String sql = "INSERT INTO comentario (contenido_id, estudiante_email, comentario, fecha) VALUES (?, ?, ?, ?)";
        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
            stmt.setInt(1, comentario.getContenidoId());
            stmt.setString(2, comentario.getEstudianteEmail());
            stmt.setString(3, comentario.getComentario());
            stmt.setTimestamp(4, Timestamp.valueOf(comentario.getFecha())); 
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Error al guardar comentario: " + e.getMessage());
            return false;
        }
    }
}
