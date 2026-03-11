package ejerciciosrepasotema2y3;

import java.util.Scanner;

public class ejercicio46 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Introduce una frase");
        String frase=sc.nextLine();

        for (int i = 0; i < frase.length(); i++) {
            System.out.println(frase.charAt(i));
        }
        sc.close();
    }
}
