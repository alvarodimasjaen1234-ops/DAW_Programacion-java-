import java.util.Scanner;
import bpc.daw.mario.Mario;

public class Ejercicio6 {
    public static void main(String[] args) {
        // Crear un objeto Scanner para leer las entradas del usuario
        Scanner scanner = new Scanner(System.in);

        // Pido las coordenadas X y Y
        System.out.print("Introduce la coordenada X: ");
        int coordenadaX = scanner.nextInt();  // Leer la coordenada X

        System.out.print("Introduce la coordenada Y: ");
        int coordenadaY = scanner.nextInt();  // Leer la coordenada Y

        // Crear un objeto Mario con las coordenadas proporcionadas
        Mario mario1 = new Mario(coordenadaX, coordenadaY);

        // Imprimir las coordenadas
        System.out.println("Las coordenadas de Mario son: (" + coordenadaX + ", " + coordenadaY + ")");
        }
    }

