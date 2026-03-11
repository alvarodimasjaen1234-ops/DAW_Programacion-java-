package ejerciciosrepasotema2y3;

import java.util.Scanner;

public class ejercicio15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Introduce un número de segundos: ");
        int segundos = sc.nextInt();

        System.out.println("El programa va a hacer una pausa...");

        try {
            Thread.sleep(segundos * 1000);
        } catch (InterruptedException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("La pausa ha terminado.");

        sc.close();
    }
}
