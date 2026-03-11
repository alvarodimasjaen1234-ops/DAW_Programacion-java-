package repaso;

import java.util.Scanner;

public class ejercicio36 {
    public static void main(String[] args) {
        System.out.println("Introduce un número entero");
        int num1=new Scanner(System.in).nextInt();
        System.out.println("Introduce otro número entero");
        int num2=new Scanner(System.in).nextInt();

        if (num1>=num2){
            System.out.println("El número 1 es mayor que el número dos");
        }else {
            System.out.println("El número 1 no es mayor, igual que el número dos");
        }
    }
}
