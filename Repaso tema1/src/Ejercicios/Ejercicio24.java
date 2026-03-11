package Ejercicios;

import java.util.Scanner;

public class Ejercicio24 {
    public static void main(String[] args){
        System.out.println("La edad de la primera persona es:");
        int edad1=new Scanner(System.in).nextInt();
        System.out.println("La edad de la segunda persona es:");
        int edad2=new Scanner(System.in).nextInt();


        System.out.println("Ambas personas son mayores de edad?: " + ((edad1>=18)&&(edad2>=18)));
        System.out.println("La primera persona es mayor que la segunda: " + (edad1>edad2));
    }
}
