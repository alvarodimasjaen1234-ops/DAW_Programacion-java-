package ejerciciosrepasotema2y3;

import java.util.Random;
import java.util.Scanner;

public class ejercicio58 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        System.out.print("Introduce el valor de N: ");
        int N = sc.nextInt();

        int[] array = new int[N];

        for (int i = 0; i < N; i++) {
            array[i] = random.nextInt(N) + 1;
        }

        for (int i = 0; i < N; i++) {
            System.out.println("En la posición " + i + " está el número " + array[i]);
        }

        sc.close();
    }
}
