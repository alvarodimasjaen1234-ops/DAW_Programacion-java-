package ejerciciosrepasotema2y3;

import java.util.Scanner;

public class ejercicio57 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Introduce un número N");
        int N= sc.nextInt();

        int[] array = new int[N];

        for (int i = 0; i < array.length; i++) {
            System.out.println(array[i]);
        }
        sc.close();
    }
}
