package Ejercicios;

import java.util.Scanner;

public class Ejercicio26 {
    public static void main(String[] args){
        System.out.println("Introduce tu nota final del examen");
        double notaFinal=new Scanner(System.in).nextDouble();

        System.out.println("¿Está aprobado?: " + (notaFinal>=5));
        System.out.println("Has supendido: " + (notaFinal<5));
    }
}
