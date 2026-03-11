package ejercicios;

import java.util.Scanner;

public class ejercicio33 {
    public static void main(String[] args) {
        System.out.println("Introduce un número");
        int num=new Scanner(System.in).nextInt();
        for (int i = 0; i < 11; i++) {
            System.out.println(num + " x " + i + " = " + num*i);
        }
    }
}
