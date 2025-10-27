package persistencia;

import modelo.Perfil;
import java.sql.*;

public class PerfilDAO {

   
    public boolean registrarPerfil(Perfil perfil) {
        String sql = "INSERT INTO perfil (email, password, nombre, apellido) VALUES (?, ?, ?, ?)";
        try (Connection con = ConexionDB.obtenerConexion();
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setString(1, perfil.getEmail());
            stmt.setString(2, perfil.getPassword());
            stmt.setString(3, perfil.getNombre());
            stmt.setString(4, perfil.getApellido());

            return stmt.executeUpdate() > 0;

        } catch (SQLIntegrityConstraintViolationException e) {
            System.err.println("El email ya está registrado.");
            return false;
        } catch (SQLException e) {
            System.err.println("Error al registrar perfil: " + e.getMessage());
            return false;
        }
    }

    
    public Perfil buscarPerfil(String email, String password) {
        String sql = "SELECT * FROM perfil WHERE email = ? AND password = ?";
        try (Connection con = ConexionDB.obtenerConexion();
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setString(1, email);
            stmt.setString(2, password);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return new Perfil(
                        rs.getString("email"),
                        rs.getString("password"),
                        rs.getString("nombre"),
                        rs.getString("apellido")
                );
            }

        } catch (SQLException e) {
            System.err.println("Error al buscar perfil: " + e.getMessage());
        }
        return null;
    }

    
    public boolean existeEmail(String email) {
        String sql = "SELECT email FROM perfil WHERE email = ?";
        try (Connection con = ConexionDB.obtenerConexion();
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setString(1, email);
            ResultSet rs = stmt.executeQuery();
            return rs.next();
        } catch (SQLException e) {
            System.err.println("Error al verificar email: " + e.getMessage());
            return false;
        }
    }
}
