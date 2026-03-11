package ejerciciosrepasotema2y3;

import java.util.Scanner;

public class ejercicio9b {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Introduce una frase");
        String frase=sc.nextLine();

        if (frase.length() % 2 == 0) {
            System.out.println("EL número de caracteres es par");
        }else {
            System.out.println("El número de caracteres es impar");
        }
    }
}
