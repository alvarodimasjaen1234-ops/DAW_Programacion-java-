package Ejercicios;

import java.util.Scanner;

public class Ejercicio20a {
    public static void main(String[] args){
    int capacidad=3;
    int viajes=15;

        System.out.println("Escribe la capacidad de otro camión:");
        int capacidadOtro=new Scanner(System.in).nextInt();

        int VIAJES= capacidad*viajes/capacidadOtro;

        System.out.println("El camión con capacidad: " + capacidadOtro + " toneladas necesitará " + VIAJES + " viajes " + "para transportar la arena");
    }
}
