package ejerciciosrepasotema2y3;

import java.util.Scanner;

public class ejercicio5b {
    public static void main(String[] args) {
        System.out.print("Introduce una frase: ");
        String frase =new  Scanner(System.in).nextLine();

        //primera letra (posición 0)
        char letra1=frase.charAt(0);


        //última letra (posición -1)
        char letra2=frase.charAt(frase.length() - 1);

        System.out.println("La primera letra es: " + letra1 + "\n" +  "y la última es: " + letra2);
    }
}
