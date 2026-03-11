package ejerciciosrepasotema2y3;

import java.util.Scanner;

public class ejercicio44b {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String palabra= "";
        int contador= 0;

        while (!palabra.equalsIgnoreCase("fin")) {
            System.out.println("Introduce una palabra, escribe 'fin' para salir");
            palabra= sc.nextLine();

            if (!palabra.equalsIgnoreCase("fin")) {
                contador++;
            }
        }
        System.out.println("Has introducido " + contador + " palabras");
        sc.close();
    }
}
