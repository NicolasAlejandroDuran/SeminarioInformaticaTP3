package controlador;

import modelo.Perfil;
import persistencia.ConexionDB;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ControlCrearPerfil {

    public boolean registrarPerfil(Perfil perfil) {
        if (existeEmail(perfil.getEmail())) {
            return false;
        }

        String sql = "INSERT INTO perfil (email, password, nombre, apellido) VALUES (?, ?, ?, ?)";
        try (Connection con = ConexionDB.obtenerConexion();
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setString(1, perfil.getEmail());
            stmt.setString(2, perfil.getPassword());
            stmt.setString(3, perfil.getNombre());
            stmt.setString(4, perfil.getApellido());

            int filas = stmt.executeUpdate();
            return filas > 0;

        } catch (Exception e) {
            System.err.println("Error al registrar perfil: " + e.getMessage());
            return false;
        }
    }


    public boolean existeEmail(String email) {
        String sql = "SELECT email FROM perfil WHERE email = ?";
        try (Connection con = ConexionDB.obtenerConexion();
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setString(1, email);
            ResultSet rs = stmt.executeQuery();
            return rs.next(); 

        } catch (Exception e) {
            System.err.println("Error al verificar existencia de email: " + e.getMessage());
            return false;
        }
    }


    public Perfil iniciarSesion(String email, String password) {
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

        } catch (Exception e) {
            System.err.println("Error al iniciar sesión: " + e.getMessage());
        }
        return null;
    }
}
