package ejerciciosrepasotema2y3;

import java.util.Scanner;

public class ejercicio59 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] dias = {"Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado", "Domingo"};

        System.out.print("Introduce una letra: ");
        char letra = sc.nextLine().toLowerCase().charAt(0);

        int contador = 0;

        for (int i = 0; i < dias.length; i++) {
            if (dias[i].toLowerCase().indexOf(letra) != -1) {
                contador++;
            }
        }

        System.out.println("Número de días que contienen la letra '" + letra + "': " + contador);

        sc.close();


    }
}
