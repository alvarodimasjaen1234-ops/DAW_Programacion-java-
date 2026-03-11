package ejercicios;

import java.util.*;
public class Ejercicio14 {
    public static void main(String[] args){
        System.out.println("Introduce numero de euros");
        double euros=new Scanner(System.in).nextDouble();
        final double CAMBIO_DOLARES = euros * 1.42;
        final double CAMBIO_LIBRAS = euros *87.13;
        final double CAMBIO_YENES = euros *113.86;
        final double CAMBIO_PESETAS = euros *166.386;

        System.out.println(CAMBIO_DOLARES + CAMBIO_LIBRAS + CAMBIO_YENES +  CAMBIO_PESETAS);
    }
}
