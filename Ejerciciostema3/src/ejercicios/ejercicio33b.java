package ejercicios;

import java.util.Scanner;

public class ejercicio33b {
    public static void main(String[] args) {
        System.out.println("Introduce un número entero");
        int num=new Scanner(System.in).nextInt();
        for (int i = 0; i < 11; i++) {
            System.out.println(num + " x " + i + " = " + num*i);

        }
    }
}
