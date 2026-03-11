package repaso;

import java.util.Scanner;

public class ejercicio40 {
    public static void main(String[] args) {
        System.out.println("Introduce un número entero");
        int numero=new Scanner(System.in).nextInt();

        if (numero % 2==0){
            System.out.println("El número es par");
        }else {
            System.out.println("No es par");
        }
    }
}
