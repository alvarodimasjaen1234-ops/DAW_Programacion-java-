package ejerciciosrepasotema2y3;

import java.util.Scanner;

public class ejercicio21b {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);

        System.out.println("Introduce un número de un ángulo comprendido entre 0 y 360");
        double angulo= sc.nextDouble();

        if (angulo > 0 && angulo <= 360) {
            double radianes=Math.toRadians(angulo);
            System.out.println("El número en radianes es: " + radianes);
        }else {
            System.out.println("El número " + angulo + " debe de estar entre 0 y 360");
        }

        sc.close();
    }
}
