package ejercicios;
import java.util.Scanner;

public class Ejercicio31 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int horasLenguajes = 128;
        int horasRedes = 192;
        int horasHardware = 96;

        int maxFaltasLenguajes = (int)(horasLenguajes * 0.2);
        int maxFaltasRedes = (int)(horasRedes * 0.2);
        int maxFaltasHardware = (int)(horasHardware * 0.2);

        System.out.println("Faltas máximas permitidas:");
        System.out.println("Lenguajes de marcas: " + maxFaltasLenguajes);
        System.out.println("Redes: " + maxFaltasRedes);
        System.out.println("Hardware: " + maxFaltasHardware);

        System.out.print("Introduce número de faltas en Redes: ");
        int faltasRedes = sc.nextInt();

        if (faltasRedes > maxFaltasRedes) {
            System.out.println("El alumno NO ha superado la cantidad de faltas permitidas en Redes.");
        } else {
            System.out.println("El alumno ha superado la cantidad de faltas permitidas en Redes.");
        }
    }
}

