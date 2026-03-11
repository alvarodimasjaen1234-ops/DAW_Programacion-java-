package ejerciciosrepasotema2y3;

import java.util.Random;
import java.util.Scanner;

public class ejercicio54 {
    public static void main(String[] args) {
        Random random=new Random();
        Scanner sc=new Scanner(System.in);

        int aleatorio= random.nextInt(101);
        int numeroUsuario= -1;

        System.out.println("Acierta el número que he pensado");

        while (numeroUsuario != aleatorio) {
            System.out.println("Introduce un número");
            numeroUsuario = sc.nextInt();

            if (numeroUsuario == aleatorio) {
                System.out.println("Has acertado");
            } else if (numeroUsuario<aleatorio) {
                System.out.println("Es un número más grande");
            }else {
                System.out.println("Es un número más pequeño");
            }
        }
        sc.close();
    }
}
