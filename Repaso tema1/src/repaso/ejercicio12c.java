package repaso;

import java.util.Scanner;

public class ejercicio12c {
    public static void main(String[] args) {
        System.out.println("Introduce el precio del producto:");
        double precio = new Scanner(System.in).nextDouble();
        System.out.println("Introduce el porcentaje de rebaja:");
        double rebaja = new Scanner(System.in).nextDouble();

        double descuento = precio*rebaja/100;
        double precioFinal = precio - descuento;

        System.out.println("Precio normal del artículo: " + precio + " euros");
        System.out.println("Porcentaje de rebaja aplicado: " + rebaja + "%");
        System.out.println("Descuento aplicado: " + descuento + " euros");
        System.out.println("Precio final del artículo: " + precioFinal + " euros");
    }
}
