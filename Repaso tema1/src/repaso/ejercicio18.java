package repaso;

import java.util.Scanner;

public class ejercicio18 {
    public static void main(String[] args) {
        //constantes
        final int sueldoHora=7;

        //variables
        double cantidad = 0; //cantidad que le gustaría cobrar, introducida por teclado
        double horas = 0; //horas qué debería dar para cobrar una cantidad introducida por teclado
        int horasAlumno1 =0; //horas a la semana primer alumno
        int horasAlumno2 = 0; //horas a la semana del segundo alumno
        int totalHoras = 0; //horas totales por semana

        //a
        System.out.println("Introduce el número de horas semanales del primer alumno:");
        horasAlumno1=new Scanner(System.in).nextInt();

        System.out.println("Introduce el número de horas semanales del segundo alumno:");
        horasAlumno2=new Scanner(System.in).nextInt();

        totalHoras=horasAlumno1+horasAlumno2*4; //Suponiendo que el mes tiene 4 semanas
        System.out.println("Cantidad que ganará en un mes: " + (totalHoras*sueldoHora) + " €. ");

        //b
        System.out.println("¿Qué cantidad te gustaría cobrar al mes?");
        cantidad=new Scanner(System.in).nextDouble();
        horas=cantidad/sueldoHora;
        System.out.println("Para ganar " + cantidad + " € en un mes, debe trabajar " + horas + "  horas ");



    }
}
