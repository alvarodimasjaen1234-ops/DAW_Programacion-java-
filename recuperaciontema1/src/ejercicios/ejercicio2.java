package ejercicios;

import java.util.Scanner;

public class ejercicio2 {
    public static void main(String[] args) {
        System.out.println("Introduce un número entero");
        double num=new Scanner(System.in).nextInt();
        double ecuacion=(num*num*num)+3*num-4;
        double solucion=6*(num*num/2-num)+3*num;

        if (ecuacion == solucion) {
            System.out.println("El número: "+ num + " es la solución ");
        }
    }
}
