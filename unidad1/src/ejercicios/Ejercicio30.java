package ejercicios;

public class Ejercicio30 {
    public static void main(String[] args) {
        double nota1 = 6.5;
        double nota2 = 4.2;
        double nota3 = 5.75;
        double nota4 = 3.5;
        double nota5 = 8;
        int faltas = 10;

        double notaMedia = (nota1 + nota2 + nota3 + nota4 + nota5) / 5;

        boolean apruebaMenosDe10 = (faltas < 10) && (notaMedia >= 5);
        boolean apruebaEntre10y20 = (faltas >= 10 && faltas <= 20) && (notaMedia >= 7);
        boolean suspensoPorFaltas = faltas > 20;

        String resultado = "El alumno está suspenso por nota.";
        if (apruebaMenosDe10 || apruebaEntre10y20) {
            resultado = "El alumno ha aprobado.";
        } else if (suspensoPorFaltas) {
            resultado = "El alumno está suspenso por número de faltas.";
        }

        System.out.println(resultado);
    }
}

