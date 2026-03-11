package ejercicios;

import java.util.Scanner;

public class Ejercicio16 {
    public static void main(String[]args){
        double dias=new Scanner(System.in).nextDouble();
        final double padrino=3.5;
        final double odisea =2.95;

        System.out.print("¿Cuántos días quiere alquilar las dos películas'? ");
        int Padrino=new Scanner (System.in).nextInt();

        System.out.print("¿Qué dinero pagarías ");
        double cantidadDinero=new Scanner (System.in).nextInt();

        double precioTotal= padrino*dias + odisea*dias;
        //boolean suficiente = cantidadDinero>=precioTotal;
        System.out.print(" ¿Es suficiente? " + precioTotal);
    }
}
