package ejercicios;

import java.util.Scanner;

public class ejercicio7 {
    public static void main(String[] args) {
        final int PRIMERO=1920;
        final int SEGUNDO=1080;

        System.out.println("Introduce la altura (en píxeles)");
        int altura=new Scanner(System.in).nextInt();
        System.out.println("Introduce la anchura (en píxeles)");
        int anchura=new Scanner(System.in).nextInt();

        if (altura == PRIMERO && anchura == SEGUNDO || anchura==PRIMERO && anchura==SEGUNDO) {
            System.out.println("Las coordenadas serían");
        }

    }
}
