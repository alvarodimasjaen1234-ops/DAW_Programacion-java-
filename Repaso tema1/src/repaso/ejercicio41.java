package repaso;

import java.util.Scanner;

public class ejercicio41 {
    public static void main(String[] args) {
        //pregunto el precio del artículo
        System.out.println("Introduce el precio del artículo");
        double precioAr=new Scanner(System.in).nextDouble();

        //pregunto la cantidad de dinero que da el cliente
        System.out.println("La cantidad que da el cliente es:");
        double cantidad=new Scanner(System.in).nextDouble();

        if (precioAr==cantidad){
            System.out.println("Que tenga un buen día");
        } else if (cantidad>precioAr) {
            System.out.println("Su vuelta es: " + (cantidad-precioAr) + " € ");
        } else if (cantidad<precioAr) {
            System.out.println("Le falta dinero");
        }
    }
}
