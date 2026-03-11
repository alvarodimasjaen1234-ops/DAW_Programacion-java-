package ejerciciosrepasotema2y3;

import java.util.Scanner;

public class ejercicio41c {
    public static void main(String[] args) {
        System.out.println("Introduce un número");
        int num1=new Scanner(System.in).nextInt();

        System.out.println("Introduce otro número");
        int num2=new Scanner(System.in).nextInt();

        for (int i = num1; i <=num2; i++) {
            System.out.println(num1);
        }
    }
}
