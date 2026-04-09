package getterssetters;

public class Contacto {

    private String nombre;
    private String telefono;
    private String email;

    public Contacto(String nombre, String telefono, String email) {
        super();
        this.nombre = nombre;
        this.telefono = telefono;
        this.email = email;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    // El telefono debe tener exactamente 8 digitos
    public void setTelefono(String telefono) {
        if (telefono == null || telefono.length() != 8) {
            System.out.println("Error: el telefono debe tener exactamente 8 digitos.");
        } else {
            this.telefono = telefono;
        }
    }

    public String getEmail() {
        return email;
    }

    // El email debe contener el caracter @
    public void setEmail(String email) {
        if (email == null || !email.contains("@")) {
            System.out.println("Error: el email no es valido (debe contener '@').");
        } else {
            this.email = email;
        }
    }

    public void mostrarContacto() {
        System.out.println("Nombre: " + nombre + " | Telefono: " + telefono + " | Email: " + email);
    }
}