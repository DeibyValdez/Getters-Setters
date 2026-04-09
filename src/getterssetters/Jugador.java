package getterssetters;

public class Jugador {

    private String nombre;
    private int puntajeActual;
    private int puntajeMaximo;

    public Jugador(String nombre, int puntajeActual, int puntajeMaximo) {
        super();
        this.nombre = nombre;
        this.puntajeActual = puntajeActual;
        this.puntajeMaximo = puntajeMaximo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getPuntajeActual() {
        return puntajeActual;
    }

    // El puntaje nunca puede ser negativo
    public void setPuntajeActual(int puntajeActual) {
        if (puntajeActual < 0) {
            System.out.println("Error: el puntaje no puede ser negativo.");
        } else {
            this.puntajeActual = puntajeActual;
        }
    }

    public int getPuntajeMaximo() {
        return puntajeMaximo;
    }

    public void setPuntajeMaximo(int puntajeMaximo) {
        this.puntajeMaximo = puntajeMaximo;
    }

    // Actualiza el maximo si el nuevo puntaje lo supera
    public void actualizarPuntaje(int nuevoPuntaje) {
        if (nuevoPuntaje < 0) {
            System.out.println("Error: el puntaje no puede ser negativo.");
            return;
        }
        puntajeActual = nuevoPuntaje;
        if (nuevoPuntaje > puntajeMaximo) {
            puntajeMaximo = nuevoPuntaje;
            System.out.println("Nuevo record! Puntaje maximo actualizado: " + puntajeMaximo);
        } else {
            System.out.println("Puntaje actual: " + puntajeActual + " | Maximo: " + puntajeMaximo);
        }
    }

    public void mostrarJugador() {
        System.out.println("Jugador: " + nombre + " | Puntaje actual: " + puntajeActual
                + " | Puntaje maximo: " + puntajeMaximo);
    }
}