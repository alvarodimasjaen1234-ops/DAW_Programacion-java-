package repaso;

import java.util.Scanner;

public class ejercicio18b {
    public static void main(String[] args) {
        //constantes
        final int sueldoHora=7;

        //variables
        double cantidad=0; //lo que le gustaria ganar introducido por teclado
        double horas=0; //horas que debería dar para cobrar la cantidad introducida
        int horasAlumno1=0;
        int horasAlumno2=0;
        int totalHoras=0;

        //a
        System.out.println("Introduce el número de horas semanales del primer alumno:");
        horasAlumno1=new Scanner(System.in).nextInt();

        System.out.println("Introduce el número de horas semanales del segundo alumno:");
        horasAlumno2=new Scanner(System.in).nextInt();

        totalHoras=horasAlumno1+horasAlumno2*4;
        System.out.println("En un mes ganara la cantidad de: " + (totalHoras*sueldoHora) + " € " );

        //b
        System.out.println("¿Qué cantidad te gustaría cobrar al mes?");
        cantidad=new Scanner(System.in).nextDouble();
        horas=cantidad/sueldoHora;
        System.out.println("Para ganar " + cantidad + "€ debe trabajar " + horas + "horas");

    }
}
