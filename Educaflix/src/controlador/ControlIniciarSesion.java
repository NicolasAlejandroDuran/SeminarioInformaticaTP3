package controlador;

import modelo.Perfil;
import persistencia.ConexionDB;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ControlIniciarSesion {

    private Perfil usuarioIngresado;

    public boolean validarDatos(String email, String password) {
        try (Connection con = ConexionDB.obtenerConexion()) {
            String sql = "SELECT * FROM perfil WHERE email = ? AND password = ?";
            PreparedStatement stmt = con.prepareStatement(sql);
            stmt.setString(1, email);
            stmt.setString(2, password);

            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                usuarioIngresado = new Perfil(
                        rs.getString("email"),
                        rs.getString("password"),
                        rs.getString("nombre"),
                        rs.getString("apellido")
                );
                return true;
            }

        } catch (Exception e) {
            System.out.println("Error al validar datos: " + e.getMessage());
        }
        return false;
    }

    public Perfil getUsuarioIngresado() {
        return usuarioIngresado;
    }
}
