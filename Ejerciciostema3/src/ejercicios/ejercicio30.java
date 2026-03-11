package ejercicios;

import java.util.Scanner;

public class ejercicio30 {
    public static void main(String[] args) {
        //preguntar una frase al usuario
        System.out.println("Introduce una frase");
        String frase=new Scanner(System.in).nextLine();

        for (int i = 0; i < frase.length(); i++) {
            System.out.println(frase.charAt(i));

        }

    }
}
