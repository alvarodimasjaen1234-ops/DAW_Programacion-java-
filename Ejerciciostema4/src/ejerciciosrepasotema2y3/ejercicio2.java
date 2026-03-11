package ejerciciosrepasotema2y3;

import java.util.Scanner;

public class ejercicio2 {
    public static void main(String[] args) {
        System.out.println("Introduce una frase");
        String frase=new Scanner(System.in).nextLine();
        System.out.println("La longitud de la frase es de " + frase.length() + " carácteres");
    }
}
