package ejercicios;

import java.util.Scanner;

public class ejercicio46 {
    public static void main(String[] args) {
        System.out.println("Introduce un número");
        int n=new Scanner(System.in).nextInt();

        //primera línea
        for (int i = 1; i <=n; i++) {
            System.out.print("*");
        }
        System.out.println("");

        //líneas intermedias
        for (int i = 1; i <= n-2; i++) {
            System.out.print("*");
            for (int j = 1; j <=n-2 ; j++) {
                System.out.print(" ");
            }
            System.out.print("*");
            System.out.println("");
        }
        //última línea
        for (int i = 1; i <=n; i++) {
            System.out.print("*");
        }
        System.out.println("");
    }
}
