package modelo;

public class Contenido {
    private int id;
    private String titulo;
    private String materia;
    private int anio;
    private String url;

    public Contenido() {
    }

    public Contenido(int id, String titulo, String materia, int anio, String url) {
        this.id = id;
        this.titulo = titulo;
        this.materia = materia;
        this.anio = anio;
        this.url = url;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getMateria() {
        return materia;
    }

    public void setMateria(String materia) {
        this.materia = materia;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }
}
