package ejerciciosrepasotema2y3;

import java.util.Scanner;

public class ejercicio44 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String palabra="";
        int contador=0;

        //hacemos el bucle mientra la palabra no sea fin
        while (!palabra.equalsIgnoreCase("fin")) {
            System.out.println("Introduce una palabra, escribe 'fin' para terminar");
            palabra=sc.nextLine();

            //contamos solo si no es fin
            if (!palabra.equalsIgnoreCase("fin")) {
                contador++;
            }

        }

        System.out.println("Has introducido " + contador + " palabras");
        sc.close();
    }
}
