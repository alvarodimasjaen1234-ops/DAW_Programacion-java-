package ejercicios;

import java.util.Scanner;

public class ejercicio8b {
    public static void main(String[] args) {
        System.out.println("¿Cuátas piezas se pueden cazar hoy?");
        int limite=new Scanner(System.in).nextInt();

        int total=0;

        System.out.println("-----Empezamos la caza");

        while (total<=limite){
            System.out.println("Introduzca el número total de piezas cazadas");
            int piezas =new Scanner(System.in).nextInt();

            total+=piezas;

            if (total>limite){
                System.out.println("El número de piezas a sido excedido");
                break;
            }
            System.out.println("Usted lleva cazadas " + total + " piezas de " + limite + " posibles");

        }
    }
}
