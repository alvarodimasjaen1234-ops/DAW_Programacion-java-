package tema3;

import java.util.Scanner;

public class ejercicio8b {
    public static void main(String[] args) {
        int totalCazadas=0;
        System.out.println("¿Cuántas piezas se pueden cazar hoy?");
        int limite=new Scanner(System.in).nextInt();
        System.out.println("-----Empezamos la caza");
        while (totalCazadas <= limite) {
            System.out.println("Introduzca el número de piezas cazadas");
            int piezas=new Scanner(System.in).nextInt();
            totalCazadas+=piezas;
            if (totalCazadas > limite) {
                System.out.println("El número de piezas ha sido excedido\nPulse una tecla para salir ");
                java.lang.String tecla =new Scanner(System.in).nextLine();
            }else {
                System.out.println("Usted lleva cazadas " + totalCazadas + " piezas de " + limite + " psibles ");
            }
        }
    }
}
