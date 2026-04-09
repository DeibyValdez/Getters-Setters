package getterssetters;

public class Persona {

    private String nombre;
    private int edad;
    private String correo;

    public Persona(String nombre, int edad, String correo) {
        super();
        this.nombre = nombre;
        this.edad = edad;
        this.correo = correo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    // La edad no puede ser negativa
    public void setEdad(int edad) {
        if (edad < 0) {
            System.out.println("Error: la edad no puede ser negativa. Se asignara 0.");
            this.edad = 0;
        } else {
            this.edad = edad;
        }
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public void mostrarInfo() {
        System.out.println("Nombre: " + nombre + " | Edad: " + edad + " | Correo: " + correo);
    }
}