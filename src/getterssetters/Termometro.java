package getterssetters;

public class Termometro {

    private double celsius;

    public Termometro(double celsius) {
        super();
        this.celsius = celsius;
    }

    public double getCelsius() {
        return celsius;
    }

    // No se permite bajar del cero absoluto
    public void setCelsius(double celsius) {
        if (celsius < -273.15) {
            System.out.println("Error: temperatura no puede ser menor al cero absoluto (-273.15 C).");
        } else {
            this.celsius = celsius;
        }
    }

    // Conversion a Fahrenheit: (C * 9/5) + 32
    public double getFahrenheit() {
        return (celsius * 9.0 / 5.0) + 32;
    }

    public void mostrarTemperatura() {
        System.out.printf("Celsius: %.2f C | Fahrenheit: %.2f F%n", celsius, getFahrenheit());
    }
}