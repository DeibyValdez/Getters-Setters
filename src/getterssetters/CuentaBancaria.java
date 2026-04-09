package getterssetters;

public class CuentaBancaria {

    private String titular;
    private double saldo;
    private int pin;

    public CuentaBancaria(String titular, double saldo, int pin) {
        super();
        this.titular = titular;
        this.saldo = saldo;
        this.pin = pin;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    // No se expone el PIN con un getter por seguridad
    public void setPin(int pin) {
        this.pin = pin;
    }

    // Solo permite el retiro si el PIN coincide y hay saldo suficiente
    public void retirar(double monto, int pinIngresado) {
        if (pinIngresado != pin) {
            System.out.println("PIN incorrecto. Retiro denegado.");
        } else if (monto <= 0) {
            System.out.println("El monto debe ser mayor a 0.");
        } else if (monto > saldo) {
            System.out.println("Saldo insuficiente.");
        } else {
            saldo -= monto;
            System.out.println("Retiro exitoso. Saldo actual: Q" + saldo);
        }
    }

    public void mostrarCuenta() {
        System.out.println("Titular: " + titular + " | Saldo: Q" + saldo);
    }
}