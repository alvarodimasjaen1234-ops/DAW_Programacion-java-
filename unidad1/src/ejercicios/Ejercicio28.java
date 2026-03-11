package ejercicios;

import java.util.Scanner;

public class Ejercicio28 {
   public static void main(String[] args){

       boolean adulto,conAdulto;
       System.out.println("¿Es adulto?");
       adulto = new Scanner(System.in).nextBoolean();
       System.out.println("¿Va acompañado?");
       conAdulto = new Scanner(System.in).nextBoolean();

       System.out.println("¿La puerta podrá abrirse?: " + (adulto || conAdulto));
    }
}
