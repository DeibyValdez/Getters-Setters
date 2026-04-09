package getterssetters;

public class Curso {

    private String nombreCurso;
    private double nota1;
    private double nota2;
    private double nota3;

    public Curso(String nombreCurso, double nota1, double nota2, double nota3) {
        super();
        this.nombreCurso = nombreCurso;
        this.nota1 = nota1;
        this.nota2 = nota2;
        this.nota3 = nota3;
    }

    public String getNombreCurso() {
        return nombreCurso;
    }

    public void setNombreCurso(String nombreCurso) {
        this.nombreCurso = nombreCurso;
    }

    public double getNota1() {
        return nota1;
    }

    // Las notas deben estar en el rango 0 - 100
    public void setNota1(double nota1) {
        if (nota1 < 0 || nota1 > 100) {
            System.out.println("Error: nota1 debe estar entre 0 y 100.");
        } else {
            this.nota1 = nota1;
        }
    }

    public double getNota2() {
        return nota2;
    }

    public void setNota2(double nota2) {
        if (nota2 < 0 || nota2 > 100) {
            System.out.println("Error: nota2 debe estar entre 0 y 100.");
        } else {
            this.nota2 = nota2;
        }
    }

    public double getNota3() {
        return nota3;
    }

    public void setNota3(double nota3) {
        if (nota3 < 0 || nota3 > 100) {
            System.out.println("Error: nota3 debe estar entre 0 y 100.");
        } else {
            this.nota3 = nota3;
        }
    }

    public double promedio() {
        return (nota1 + nota2 + nota3) / 3;
    }

    // Aprobado si el promedio es mayor o igual a 61
    public String estado() {
        return promedio() >= 61 ? "Aprobado" : "Reprobado";
    }

    public void mostrarCurso() {
        System.out.println("Curso: " + nombreCurso);
        System.out.println("Notas: " + nota1 + ", " + nota2 + ", " + nota3);
        System.out.printf("Promedio: %.2f%n", promedio());
        System.out.println("Estado: " + estado());
    }
}