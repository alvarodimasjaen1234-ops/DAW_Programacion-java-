package ejercicios;

import java.util.Scanner;

public class ejercicio4 {
    public static void main(String[] args) {
        int num1;
        int num2;
        System.out.println("Introduce un número por teclado");
        num1=new Scanner(System.in).nextInt();
        System.out.println("Introduce otro número por teclado");
        num2=new Scanner(System.in).nextInt();

        if (num1*num1==num2 || num2*num2==num1) {
            System.out.println("el cuadrado de: " + num1 + " es " + num2);
        }
    }
}
