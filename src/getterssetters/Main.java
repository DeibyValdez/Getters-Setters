package getterssetters;

public class Main {

    public static void main(String[] args) {

        // Ejercicio 1: Persona Encapsulada
        System.out.println("=== Ejercicio 1: Persona Encapsulada ===");
        Persona persona = new Persona("Deiby", 18, "deiby@correo.com");
        persona.mostrarInfo();
        persona.setEdad(-5);
        System.out.println();

        // Ejercicio 2: Producto con Validaciones
        System.out.println("=== Ejercicio 2: Producto con Validaciones ===");
        Producto producto = new Producto(101, "Cuaderno", 15.50, 10);
        producto.mostrarProducto();
        producto.vender(3);
        producto.vender(20);
        producto.setPrecio(-5);
        System.out.println();

        // Ejercicio 3: Cuenta con PIN
        System.out.println("=== Ejercicio 3: Cuenta con PIN ===");
        CuentaBancaria cuenta = new CuentaBancaria("Carlos Gomez", 500.0, 1234);
        cuenta.mostrarCuenta();
        cuenta.retirar(100.0, 1234);
        cuenta.retirar(100.0, 9999);
        System.out.println();

        // Ejercicio 4: Curso y Calificaciones
        System.out.println("=== Ejercicio 4: Curso y Calificaciones ===");
        Curso curso1 = new Curso("Programacion 1", 75, 80, 90);
        curso1.mostrarCurso();
        Curso curso2 = new Curso("Matematicas", 40, 50, 55);
        curso2.mostrarCurso();
        System.out.println();

        // Ejercicio 5: Estudiante y Beca
        System.out.println("=== Ejercicio 5: Estudiante y Beca ===");
        Estudiante est1 = new Estudiante("0905-25-14041", "Deiby", 90);
        est1.mostrarEstudiante();
        Estudiante est2 = new Estudiante("0905-25-99999", "Maria", 70);
        est2.mostrarEstudiante();
        System.out.println();

        // Ejercicio 6: Termometro Inteligente
        System.out.println("=== Ejercicio 6: Termometro Inteligente ===");
        Termometro termo = new Termometro(100);
        termo.mostrarTemperatura();
        termo.setCelsius(-273.15);
        termo.mostrarTemperatura();
        termo.setCelsius(-300);
        System.out.println();

        // Ejercicio 7: Reloj con Formato
        System.out.println("=== Ejercicio 7: Reloj con Formato ===");
        Reloj reloj = new Reloj(14, 35, 9);
        System.out.println("Hora actual: " + reloj.mostrarHora());
        reloj.setHora(25);
        reloj.setMinuto(61);
        System.out.println();

        // Ejercicio 8: Contacto con Telefono
        System.out.println("=== Ejercicio 8: Contacto con Telefono ===");
        Contacto contacto = new Contacto("Ana Lopez", "55551234", "ana@mail.com");
        contacto.mostrarContacto();
        contacto.setTelefono("123");
        contacto.setEmail("correosinArroba");
        System.out.println();

        // Ejercicio 9: Juego con Puntaje Maximo
        System.out.println("=== Ejercicio 9: Juego con Puntaje Maximo ===");
        Jugador jugador = new Jugador("Player1", 0, 0);
        jugador.actualizarPuntaje(150);
        jugador.actualizarPuntaje(300);
        jugador.actualizarPuntaje(200);
        jugador.actualizarPuntaje(-10);
        jugador.mostrarJugador();
        System.out.println();

        // Ejercicio 10: Factura con Total
        System.out.println("=== Ejercicio 10: Factura con Total ===");
        Factura factura = new Factura("FAC-001", "Lapices de colores", 5, 12.75);
        factura.mostrarFactura();
        factura.setCantidad(-3);
        factura.setPrecioUnitario(0);
    }
}