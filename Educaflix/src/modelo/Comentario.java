package modelo;

import java.time.LocalDateTime;

public class Comentario {
    private int id;
    private String estudianteEmail;
    private int contenidoId;
    private String comentario;
    private LocalDateTime fecha;

    public Comentario() {
    }

    public Comentario(String estudianteEmail, int contenidoId, String comentario, LocalDateTime fecha) {
        this.estudianteEmail = estudianteEmail;
        this.contenidoId = contenidoId;
        this.comentario = comentario;
        this.fecha = fecha;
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

    public String getComentario() {
        return comentario;
    }

    public void setComentario(String comentario) {
        this.comentario = comentario;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }
}
