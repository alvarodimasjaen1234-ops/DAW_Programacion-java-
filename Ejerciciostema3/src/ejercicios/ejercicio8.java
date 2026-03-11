package ejercicios;

import bpc.daw.consola.Teclado;

import java.util.Scanner;

public class ejercicio8 {
    public static void main(String[] args) {
        //El usuario tiene que ingresar las piezas cazadas
        System.out.println("¿Cuántas piezas se pueden cazar hoy?");
        int limite= new Scanner(System.in).nextInt();

        int total=0;

        //Empezamos la caza
        System.out.println("---Empezamos la caza");

        while (total<=limite){
            System.out.println("Introduzca el número de piezas cazadas");
            int piezas=new Scanner(System.in).nextInt();

            total+=piezas;

            //si el total es mayor que el límite el número ha sido excedido
            if (total>limite){
                System.out.println("El límite de piezas de hoy ha sido excedido");
                break;
            }
            System.out.println(" Usted lleva cazadas: " + total + " piezas de " + limite + " posibles ");

        }
        System.out.println("Pulse una tecla para finalizar");

    }
}
