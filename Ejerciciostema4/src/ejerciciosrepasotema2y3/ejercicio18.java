package ejerciciosrepasotema2y3;

import java.util.Scanner;

public class ejercicio18 {
    public static void main(String[] args) {
        System.out.println("Introduce un número");
        int num1=new Scanner(System.in).nextInt();

        System.out.println("Introduce otro número");
        int num2=new Scanner(System.in).nextInt();

        if (num1 > num2) {
            System.out.println("El primer número es mayor que el segundo ");
        } else if (num2>num1) {
            System.out.println("El segundo número es mayor que el primero");
        }
    }
}
