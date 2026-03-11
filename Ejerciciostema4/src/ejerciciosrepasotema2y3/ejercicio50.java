package ejerciciosrepasotema2y3;

import java.util.Scanner;

public class ejercicio50 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Introduce un número por teclado");
        int num=sc.nextInt();

        for (int i = num; i >=0 ; i--) {
            System.out.println(i);

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println(e.getMessage());
            }
        }
        sc.close();
    }
}
