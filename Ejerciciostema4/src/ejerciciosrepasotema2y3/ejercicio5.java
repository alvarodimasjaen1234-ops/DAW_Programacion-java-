package ejerciciosrepasotema2y3;

import java.util.Scanner;

public class ejercicio5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Introduce una frase: ");
        String frase = sc.nextLine();

        // Primera letra (posición 0)
        char primera = frase.charAt(0);

        // Última letra (posición length - 1)
        char ultima = frase.charAt(frase.length() - 1);

        System.out.println("Primera letra: " + primera);
        System.out.println("Última letra: " + ultima);

        sc.close();
    }
}
