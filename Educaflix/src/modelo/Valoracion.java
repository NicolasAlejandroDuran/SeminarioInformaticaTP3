package modelo;

public class Valoracion {
    private int id;
    private String estudianteEmail;
    private int contenidoId;
    private int puntaje;

    public Valoracion() {
    }

    public Valoracion(String estudianteEmail, int contenidoId, int puntaje) {
        this.estudianteEmail = estudianteEmail;
        this.contenidoId = contenidoId;
        this.puntaje = puntaje;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getEstudianteEmail() {
        return estudianteEmail;
    }

    public void setEstudianteEmail(String estudianteEmail) {
        this.estudianteEmail = estudianteEmail;
    }

    public int getContenidoId() {
        return contenidoId;
    }

    public void setContenidoId(int contenidoId) {
        this.contenidoId = contenidoId;
    }

    public int getPuntaje() {
        return puntaje;
    }

    public void setPuntaje(int puntaje) {
        this.puntaje = puntaje;
    }
}
