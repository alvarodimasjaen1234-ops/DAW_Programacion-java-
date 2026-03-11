package ejerciciosrepasotema2y3;

import java.util.Scanner;

public class ejercicio41d {
    public static void main(String[] args) {
        System.out.println("Introduce un número");
        int num1=new Scanner(System.in).nextInt();

        System.out.println("Introduce otro número");
        int num2=new Scanner(System.in).nextInt();

        int i= num1;

        do {
            System.out.println(i);
            i++;
        }while (i<=num2);
    }
}
