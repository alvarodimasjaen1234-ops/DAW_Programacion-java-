package repaso;

import java.util.Scanner;

public class ejercicio12 {
    public static void main(String[] args) {
        System.out.println("Introduce un número con decimales");
        double precioNormal=new Scanner(System.in).nextDouble();
        System.out.println("Introduce otro número con decimales");
        double porcentajeRebaja=new Scanner(System.in).nextDouble();

        double descuento=precioNormal*porcentajeRebaja/100;
        double precioFinal= precioNormal-descuento;

        System.out.println("Precio normal del artículo: " + precioNormal + " € ");
        System.out.println("Porcentaje de rebaja aplicado: " + porcentajeRebaja + " % ");
        System.out.println("Descuento aplicado: " + descuento + " € ");
        System.out.println("Precio final del artículo: " + precioFinal + " € ");
    }
}
