package ejerciciosrepasotema2y3;

import java.util.Scanner;

public class ejercicio7 {
    public static void main(String[] args) {
        System.out.println("Introduce una frase");
        String frase=new Scanner(System.in).nextLine();

        int posicion=frase.indexOf("a");

        if (posicion != -1) {
            System.out.println("La primera 'a' está en la posción: " + posicion);
        }else {
            System.out.println("La frase: " + frase  + " no contiene la letra 'a'. ");
        }
    }
}
