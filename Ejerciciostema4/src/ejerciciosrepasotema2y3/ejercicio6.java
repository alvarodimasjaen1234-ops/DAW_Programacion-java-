package ejerciciosrepasotema2y3;

import java.util.Scanner;

public class ejercicio6 {
    public static void main(String[] args) {
        System.out.println("Introduce una frase");
        String frase=new Scanner(System.in).nextLine();

        //pasamos a la frase a minúsculas
        frase=frase.toLowerCase();

        if (frase.indexOf("a") != -1) {
            System.out.println("La frase contiene la letra 'a'.");
        }else {
            System.out.println("La frase no contiene la letra 'a'.");
        }
    }
}
