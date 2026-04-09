package getterssetters;

public class Reloj {

    private int hora;
    private int minuto;
    private int segundo;

    public Reloj(int hora, int minuto, int segundo) {
        super();
        this.hora = hora;
        this.minuto = minuto;
        this.segundo = segundo;
    }

    public int getHora() {
        return hora;
    }

    // Hora valida: 0 - 23
    public void setHora(int hora) {
        if (hora < 0 || hora > 23) {
            System.out.println("Error: la hora debe estar entre 0 y 23.");
        } else {
            this.hora = hora;
        }
    }

    public int getMinuto() {
        return minuto;
    }

    // Minutos y segundos validos: 0 - 59
    public void setMinuto(int minuto) {
        if (minuto < 0 || minuto > 59) {
            System.out.println("Error: los minutos deben estar entre 0 y 59.");
        } else {
            this.minuto = minuto;
        }
    }

    public int getSegundo() {
        return segundo;
    }

    public void setSegundo(int segundo) {
        if (segundo < 0 || segundo > 59) {
            System.out.println("Error: los segundos deben estar entre 0 y 59.");
        } else {
            this.segundo = segundo;
        }
    }

    public String mostrarHora() {
        return String.format("%02d:%02d:%02d", hora, minuto, segundo);
    }
}