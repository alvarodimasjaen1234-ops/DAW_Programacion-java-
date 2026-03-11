package ejerciciosrepasotema2y3;

import java.util.Scanner;

public class ejercicio48 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Introduce una frase");
        String frase=sc.nextLine();

        int contador=0;

        for (int i = 0; i < frase.length(); i++) {
            char letra=frase.charAt(i);

            if (letra == 'a') {
                contador++;
            }
        }
        System.out.println("Número de 'a' minúsculas: " + contador);
        sc.close();
    }
}
