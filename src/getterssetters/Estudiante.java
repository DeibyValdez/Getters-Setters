package getterssetters;

public class Estudiante {

    private String carnet;
    private String nombre;
    private double promedio;

    public Estudiante(String carnet, String nombre, double promedio) {
        super();
        this.carnet = carnet;
        this.nombre = nombre;
        this.promedio = promedio;
    }

    public String getCarnet() {
        return carnet;
    }

    public void setCarnet(String carnet) {
        this.carnet = carnet;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPromedio() {
        return promedio;
    }

    public void setPromedio(double promedio) {
        if (promedio < 0 || promedio > 100) {
            System.out.println("Error: el promedio debe estar entre 0 y 100.");
        } else {
            this.promedio = promedio;
        }
    }

    // Beca si el promedio es 85 o mas
    public boolean esBecado() {
        return promedio >= 85;
    }

    public void mostrarEstudiante() {
        System.out.println("Carnet: " + carnet + " | Nombre: " + nombre
                + " | Promedio: " + promedio + " | Becado: " + esBecado());
    }
}