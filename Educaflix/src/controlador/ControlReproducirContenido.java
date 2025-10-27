package controlador;

public class ControlReproducirContenido {

    public void reproducir(String url) {
        try {
            
            java.awt.Desktop.getDesktop().browse(new java.net.URI(url));
        } catch (Exception e) {
            System.out.println("Error al abrir el contenido: " + e.getMessage());
        }
    }
}
