package ejercicios;

import java.util.Scanner;

public class ejercicio30b {
    public static void main(String[] args) {
        //le pido al usuario la frase
        System.out.println("Introduce una frase");
        String frase=new Scanner(System.in).nextLine();

        //hago el for
        for (int i = 0; i < frase.length(); i++) {
            System.out.println(frase.charAt(i));

        }
    }
}
