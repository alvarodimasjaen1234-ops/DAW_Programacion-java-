package Ejercicios;

import java.util.Scanner;

public class Ejercicio8b {
    public static void main(String[] args){
        //Creamos las variables que nos da el ejercicio
        double elPadrino=3.5;
        double odisea2001=2.95;
        //Pedimos al programa que nos introduz por teclado el número de días
        System.out.println("¿Cuántos días queremos alquilar las pelíulas?");
        int dias=new Scanner(System.in).nextInt();
        //Tenemos que averiguar si dicho dinero es suficiente
        System.out.println("¿Tenemos suficiente dinero para pagar?");
        double cantidad=new Scanner(System.in).nextDouble();

        double total= dias*(elPadrino+odisea2001);
        System.out.println("El total a pagar es: " + total + "€");

        if (cantidad>=total){
            System.out.println("Tiene dinero");
        }else {
            System.out.println("No tiene dinero");
        }



    }
}
