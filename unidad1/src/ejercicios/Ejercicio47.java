package ejercicios;

import java.util.Scanner;

public class Ejercicio47 {
    public static void main(String[] args){
        int dinero=1278;
        int billete500 = dinero /500;
        dinero = dinero % 500;

        int billete100 = dinero /100;
        dinero = dinero % 100;

        int billete50 = dinero /50;
        dinero = dinero % 50;

        int billete20 = dinero /20;
        dinero = dinero % 20;

        int billete10 = dinero /10;
        dinero = dinero % 10;

        int monedas2 = dinero /2;
        dinero = dinero % 2;

        int monedas1 = dinero; //Lo que da es 0 o 1

        System.out.println("Billetes de 500€: " + billete500);
        System.out.println("Billetes de 100€: " + billete100);
        System.out.println("Billetes de 50€: " + billete50);
        System.out.println("Billetes de 20€: " + billete20);
        System.out.println("Billetes de 10€: " + billete10);
        System.out.println("Monedas de 2€: " + monedas2);
        System.out.println("Monedas de 1€: " + monedas1);
    }
}
