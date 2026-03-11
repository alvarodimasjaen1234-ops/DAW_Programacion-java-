package Ejercicios;

import java.util.Scanner;

public class Ejercicio10 {
    public static void main(String[] args){
    //constantes
        double PRECIO_HORA=7; //contiene lo que cobra por hora
        //Lo que me pide por pantalla
        System.out.println("Introduce el número de horas del primer alumno");
        int horasAlum1=new Scanner(System.in).nextInt();

        System.out.println("Introduce el número de horas del segundo alumno");
        int horasAlum2=new Scanner(System.in).nextInt();

        int totalHoras=(horasAlum1*horasAlum2)*4;
        //Lo que ganará en un mes
        System.out.println("Cantidad que ganará en un mes: " + totalHoras);

        System.out.println("Para ganar en un mes 900€ tiene que dar: " + totalHoras*30 + " horas ");

    }
}
