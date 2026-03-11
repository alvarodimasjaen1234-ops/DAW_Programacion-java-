package repaso;

import java.util.Scanner;

public class ejercicio33 {
    public static void main(String[] args) {
        int numAlumnos;
        double porcentajeAprobados;
        double porcentajeSuspensos;
        int numAprobados;
        int numSuspensos;
        int numNoPresentados;

        System.out.println("Introduce el número de alumnos");
        numAlumnos = new Scanner(System.in).nextInt();
        System.out.println("Introduce el porcentaje de aprobados");
        porcentajeAprobados = new Scanner(System.in).nextDouble();
        System.out.println("Introduce el porcentaje de suspensos");
        porcentajeSuspensos = new Scanner(System.in).nextDouble();

        numAprobados =  (int)(numAlumnos*porcentajeAprobados/100);
        numSuspensos = (int)(numAlumnos*porcentajeSuspensos/100);
        numNoPresentados = numAlumnos-(numAprobados+numSuspensos);

        System.out.println("El número de aprobados es: "
                + numAprobados + "; el número de suspensos es: "
                + numSuspensos +
                " y el número de no presentados es: " + numNoPresentados);
    }
}
