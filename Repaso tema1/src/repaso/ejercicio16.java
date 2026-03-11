package repaso;

import java.util.Scanner;

public class ejercicio16 {
    public static void main(String[] args) {
        final double elPadrino=3.5;
        final double Odisea=2.95;

        System.out.println("¿Cuántos días quiere alquilar las películas de 'El Padrino' y '2001 Odisea en el espacio'?");
        int dias = new Scanner(System.in).nextInt();

        System.out.println("¿Qué cantidad traes para pagar?");
        double cantidad = new Scanner(System.in).nextDouble();

        double total=dias*(elPadrino+Odisea);

        System.out.println("El total a pagar es: " + total);
        System.out.println("¿Tiene dinero suficiente? " + (cantidad>=total));
    }
}
