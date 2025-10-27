package controlador;

import modelo.Contenido;
import persistencia.ConexionDB;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class ControlListarContenido {

    public List<Contenido> obtenerContenidos() {
        List<Contenido> lista = new ArrayList<>();
        try (Connection con = ConexionDB.obtenerConexion()) {
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM contenido");

            while (rs.next()) {
            	Contenido c = new Contenido(
                        rs.getInt("id"),
                        rs.getString("titulo"),
                        rs.getString("materia"),
                        rs.getInt("anio"),
                        rs.getString("url")
                );
                lista.add(c);
            }

        } catch (Exception e) {
            System.out.println("Error al obtener contenidos: " + e.getMessage());
        }
        return lista;
    }
}
