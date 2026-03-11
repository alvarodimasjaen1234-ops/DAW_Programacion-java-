package Ejercicios;

import java.util.Scanner;

public class ejercicio22 {
    public static void main(String[] args) {
        System.out.println("Introduce un número entero");
        int num=new Scanner(System.in).nextInt();
        String[] palabras=new String[num];
        for (int i = 0; i < num; i++) {
            System.out.println("Introduce una palabra");
            palabras[i]=new Scanner(System.in).nextLine();
        }
        System.out.println("{");
        for (int i = 0; i < palabras.length-1; i++) {
            System.out.println(palabras[i] + " , ");
        }
        System.out.println(palabras[palabras.length-1]+ "}");
        System.out.println("Palabras que contiene la 'a'");
        for (String palabra : palabras){
            if (palabra.contains("a")) {
                System.out.println(palabra);
            }
        }
    }
}
