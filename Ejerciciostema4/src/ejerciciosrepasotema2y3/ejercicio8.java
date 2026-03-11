package ejerciciosrepasotema2y3;

import java.util.Scanner;

public class ejercicio8 {
    public static void main(String[] args) {
        System.out.println("Introduce una frase");
        String frase=new Scanner(System.in).nextLine();

        System.out.println("Introduce un número entre 0 y la longitud de la frase");
        int num=new Scanner(System.in).nextInt();


        if (num >= 0 && num <frase.length()) {
            char letra =frase.charAt(num);
            System.out.println("La letra en la posición " + num + " es: " + letra);
        }else {
            System.out.println("El número " + num + " no es una opción válida");
        }


    }
}
