package repaso;

import java.util.Scanner;

public class ejercicio33b {
    public static void main(String[] args) {
        int numAlumnos;
        double porcentajeAprobados;
        double porcentajeSuspensos;
        int numAprobados;
        int numSuspensos;
        int numeroNoPresentados;

        System.out.println("Introduce el número de alumnos");
        numAlumnos=new Scanner(System.in).nextInt();
        System.out.println("Introduce el porcentaje de aprobados");
        porcentajeAprobados=new Scanner(System.in).nextInt();
        System.out.println("Introduce el porcentaje de suspensos");
        porcentajeSuspensos=new Scanner(System.in).nextInt();

        numAprobados=(int)(numAlumnos*porcentajeAprobados/100);
        numSuspensos=(int)(numAlumnos*porcentajeSuspensos/100);
        numeroNoPresentados=numAlumnos-(numAprobados+numSuspensos);

        System.out.println("El número de aporbados es: " + numAprobados + " ; El número de suspensos es: " +
                numSuspensos + " El número de no presentados es: "
                + numeroNoPresentados);
    }
}
