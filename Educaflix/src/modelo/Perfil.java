package modelo;

public class Perfil extends Persona {
    private String email;
    private String password;

    public Perfil() {
        super();
    }

    public Perfil(String email, String password, String nombre, String apellido) {
        super(nombre, apellido);
        this.email = email;
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    @Override
    public String mostrarInformacion() {
        return "Perfil de " + getNombre() + " " + getApellido() +
               " (" + email + ")";
    }
}
