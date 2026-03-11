package ejerciciosrepasotema2y3;

import java.util.Scanner;

public class ejercicio10 {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);

        System.out.println("Introduce una frase");
        String frase=sc.nextLine();

        if (!frase.endsWith(".")) {
           frase= frase + ".";
        }
        System.out.println(frase);

        sc.close();
    }
}
