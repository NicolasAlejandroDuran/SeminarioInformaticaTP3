package controlador;

import vista.PantallaIniciarSesion;
import vista.PantallaListarContenido;

public class ControlCambiarSesion {

    private PantallaListarContenido pantallaActual;

    public ControlCambiarSesion(PantallaListarContenido pantallaActual) {
        this.pantallaActual = pantallaActual;
    }

    public void cerrarSesion() {
        
        if (pantallaActual != null) {
            pantallaActual.dispose();
            System.out.println("Sesión cerrada correctamente.");
        }

            redirigirMenu();
    }

    private void redirigirMenu() {
        PantallaIniciarSesion nuevaPantalla = new PantallaIniciarSesion();
        nuevaPantalla.setVisible(true);
        System.out.println("Redirigiendo a la pantalla de inicio de sesión...");
    }
}
