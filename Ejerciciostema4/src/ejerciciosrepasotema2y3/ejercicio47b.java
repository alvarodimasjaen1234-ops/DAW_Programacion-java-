package ejerciciosrepasotema2y3;

import java.util.Scanner;

public class ejercicio47b {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Introduce un número");
        int N= sc.nextInt();

        for (int i = 1; i <=N ; i++) {
            if (i % 2 != 0) {
                System.out.println("-");
            }else {
                System.out.println(".");
            }
        }
        System.out.println();
        sc.close();
    }
}
