package ejercicios;

import java.util.Scanner;

public class ejercicio1 {
    public static void main(String[] args) {
        int num1;
        int num2;
        System.out.println("Introduce un número");
        num1=new Scanner(System.in).nextInt();
        System.out.println("Introduce otro número");
        num2=new Scanner(System.in).nextInt();
        double divisor=num1/num2;

        if (num1 < 0 || num2 < 0) {
            System.out.println("Error");
        } else if (divisor==0) {
            System.out.println("El número 1 es divisor del segundo");

        }
    }
}
