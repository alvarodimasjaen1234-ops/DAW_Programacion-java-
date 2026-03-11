package ejercicios;

import java.util.Scanner;
public class Ejercicio49 {
        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);

            // Pedimos al usuario su número
            System.out.print("Introduce tu número (5 cifras): ");
            int numero = scanner.nextInt();

            // Pedimos al usuario el número premiado
            System.out.print("Introduce el número premiado (5 cifras): ");
            int numeroPremiado = scanner.nextInt();

            // Verificamos si el número coincide exactamente
            if (numero == numeroPremiado) {
                System.out.println("¡Número premiado!");
            } else {
                // Sacamos primera y última cifra de ambos
                int primeraNumero = numero / 10000;
                int ultimaNumero = numero % 10;

                int primeraPremiado = numeroPremiado / 10000;
                int ultimaPremiado = numeroPremiado % 10;

                // Verificamos si tiene reintegro
                if (primeraNumero == primeraPremiado && ultimaNumero == ultimaPremiado) {
                    System.out.println("¡Tienes reintegro!");
                } else {
                    System.out.println("No has ganado.");
                }
            }

            // Cerramos el scanner
            scanner.close();
        }
    }

