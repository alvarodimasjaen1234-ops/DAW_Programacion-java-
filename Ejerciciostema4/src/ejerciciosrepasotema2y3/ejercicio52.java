package ejerciciosrepasotema2y3;

import java.util.Scanner;

public class ejercicio52 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Introduce un número A");
        int A=sc.nextInt();

        System.out.println("Introduce un número B");
        int B=sc.nextInt();

        for (int i = 1; i <= B; i++) {
            int resultado=(int) Math.pow(A,B);
            System.out.println("La potencia de a elevado a b es: " + resultado );
        }
        sc.close();
    }
}
