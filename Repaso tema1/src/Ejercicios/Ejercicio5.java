package Ejercicios;

import java.util.Scanner;

public class Ejercicio5 {
    public static void main(String[] args){
        System.out.println("Introduce el número de horas:");
        int horas=new Scanner(System.in).nextInt();

        System.out.println("Introduce el número de minutos: ");
        int minutos=new Scanner(System.in).nextInt();

        System.out.println("Introduce el numero de segundos: ");
        int segundos=new Scanner(System.in).nextInt();

       minutos += horas*60;
       segundos +=minutos*60; //segundos = segundos + minutos*60;


        System.out.println("El número total de segundos es: " + segundos );
    }
}
