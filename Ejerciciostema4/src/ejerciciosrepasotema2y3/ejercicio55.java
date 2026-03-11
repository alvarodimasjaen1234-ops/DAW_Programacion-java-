package ejerciciosrepasotema2y3;

import java.util.Random;
import java.util.Scanner;

public class ejercicio55 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int vidas = 3;
        int puntos = 0;

        System.out.println("Bienvenido al juego de sumas. Tienes 3 vidas.");

        while (vidas > 0) {
            int num1 = random.nextInt(91) + 10;
            int num2 = random.nextInt(91) + 10;

            int sumaCorrecta = num1 + num2;

            System.out.println("¿Cuánto es " + num1 + " + " + num2 + "?");
            int respuesta = sc.nextInt();

            if (respuesta == sumaCorrecta) {
                puntos += 20;
                System.out.println("¡Correcto! Puntos: " + puntos);
            } else {
                vidas--;
                System.out.println("Incorrecto. Te quedan " + vidas + " vidas.");
            }
        }

        System.out.println("Juego terminado. Has conseguido " + puntos + " puntos.");
        sc.close();
    }
}
