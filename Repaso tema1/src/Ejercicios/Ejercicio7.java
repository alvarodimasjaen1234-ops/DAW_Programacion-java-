package Ejercicios;

import java.util.Scanner;

public class Ejercicio7 {
    public static void main(String[] args){
        System.out.println("Introduce la temperatura a grados Centígrados");
        int gradosCentigrados = new Scanner(System.in).nextInt();

        double farenheit = (gradosCentigrados*9)/5+32;

        System.out.println("La temperatura en grados farenheint: " + farenheit);
        }
    }
