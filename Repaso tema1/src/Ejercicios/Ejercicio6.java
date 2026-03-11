package Ejercicios;

import java.util.Scanner;

public class Ejercicio6 {
    public static void main(String[] args){
        double CAMBIO_DE_DOLARES=1.42;
        double CAMBIO_DE_LIBRAS=87.13;
        double CAMBIO_DE_YENS=113.86;
        double CAMBIO_DE_PESETAS=166.386;

        System.out.println("Introduce la cantidad en euros:");
        double cantidad=new Scanner(System.in).nextDouble();

        double dolares=cantidad*CAMBIO_DE_DOLARES;
        double libras=cantidad*CAMBIO_DE_LIBRAS;
        double yens=cantidad*CAMBIO_DE_YENS;
        double pesetas=cantidad*CAMBIO_DE_PESETAS;

        System.out.println(cantidad + "euros son: " + dolares + "$");
        System.out.println(cantidad + "euros son: " + libras + "₤");
        System.out.println(cantidad + "euros son: " + yens + "\uffe5");
        System.out.println(cantidad + "euros son: " + pesetas + "\u20A7");
    }
}
