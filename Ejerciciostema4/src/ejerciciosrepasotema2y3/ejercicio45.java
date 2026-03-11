package ejerciciosrepasotema2y3;

import java.util.Scanner;

public class ejercicio45 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String asterísco="*";

        System.out.println("Introduce un número");
        int N= sc.nextInt();

        for (int i = 1; i <=N; i++) {
            System.out.print(asterísco);
        }
    }
}
