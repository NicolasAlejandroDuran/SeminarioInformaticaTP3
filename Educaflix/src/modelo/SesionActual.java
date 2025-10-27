package modelo;

public class SesionActual {
    private static String emailUsuario;

    
    public static void iniciarSesion(String email) {
        emailUsuario = email;
    }

    
    public static String getEmailUsuario() {
        return emailUsuario;
    }

    
    public static void cerrarSesion() {
        emailUsuario = null;
    }
}
