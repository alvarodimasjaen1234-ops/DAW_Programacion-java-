package Ejercicios;

import bpc.daw.objetos.DepositoAgua;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ejercicio8 {
    public static void main(String[] args) {
        List<DepositoAgua> lista=new ArrayList<>();
        for (int i =0; i <50 ; i++) {
            lista.add(new DepositoAgua(0,100));
        }
        String opcion="";
        while (!opcion.equals("5")) {
            System.out.println("\n\t1. Dibujar depósito" +
                    "\n\t2. Rellenar depósito" +
                    "\n\t3. Vaciar depósito" +
                    "\n\t4. Añadir depósito" +
                    "\n\t5. Salir");
            opcion=new Scanner(System.in).nextLine();
            switch (opcion) {
                case "1"->{
                    System.out.println("Introduce el número del depósito");
                    int num=new Scanner(System.in).nextInt();
                    lista.get(num).dibujar();
                }
                case "2"-> {
                    System.out.println("Introduce el número del depósito");
                    int num=new Scanner(System.in).nextInt();
                    System.out.println("Introduce la cantidad de agua");
                    int cantidad=new Scanner(System.in).nextInt();
                    for (int i =0; i <cantidad ; i++) {
                        lista.get(num).añadirLitro();
                    }
                }
                case "3" -> {
                    System.out.println("Introduce el número del depósito");
                    int num=new Scanner(System.in).nextInt();
                    for (int i = 0; i <lista.get(num).getCantidadActual() ; i++) {
                        lista.get(num).retirarLitro();
                    }
                }
                case "4" -> {
                    lista.add(new DepositoAgua(0,100));
                    System.out.println("La posición del nuevo depósito es: " + (lista.size()-1));
                }
                case "5" -> {
                    System.out.println("Has elegido salir");
                }
            }
        }
    }
}
