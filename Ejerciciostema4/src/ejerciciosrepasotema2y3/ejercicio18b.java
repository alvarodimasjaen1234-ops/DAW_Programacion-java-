package ejerciciosrepasotema2y3;

import java.util.Scanner;

public class ejercicio18b {
    public static void main(String[] args) {
        System.out.println("Introduce un número");
        int num1=new Scanner(System.in).nextInt();

        System.out.println("Introduce otro número");
        int num2=new Scanner(System.in).nextInt();

        int max=Math.max(num1,num2);

        System.out.println("El número más grande es: " + max);
    }
}
