package Ejercicios;

import java.util.Scanner;

public class Ejercicio4 {
    public static void main(String[] args){
        System.out.println("Introduce el precio normal del artículo");
        double precioNormal=new Scanner(System.in).nextDouble();
        System.out.println("Introduce el porcentaja de rebaja del artículo");
        double rebaja= new Scanner(System.in).nextDouble();

        double descuento= precioNormal*rebaja/100;
        double precioFinal= precioNormal-descuento;

        System.out.println("El precio normal del artículo: " + precioNormal  + "€");
        System.out.println("El porcentaje de rebaja aplicado: " + rebaja + "%");
        System.out.println("Descuento aplicado es: " + descuento + "€");
        System.out.println("Precio final del artículo es: " + precioFinal + "€");
    }
}
