package repaso;

import java.util.Scanner;

public class ejercicio16b {
    public static void main(String[] args) {
        final  double PRECIO_ELPADRINO=3.5;
        final  double PRECIO_ODISEA=3.5;

        System.out.println("¿Cuántos días quiere alquilar las películas de 'El Padrino' y '2001 Odisea en el espacio'?");
        int dias = new Scanner(System.in).nextInt();

        System.out.println("¿Qué cantidad trae para pagar?");
        double cantidad= new Scanner(System.in).nextDouble();

        double total=dias*(PRECIO_ELPADRINO+PRECIO_ODISEA);

        System.out.println("El total a pagar es: " + total);
        System.out.println("¿Tienes suficiente diner? " + (cantidad>=total));

    }
}
