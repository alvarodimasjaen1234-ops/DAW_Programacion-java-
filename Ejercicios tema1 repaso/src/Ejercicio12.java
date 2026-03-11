import java.util.Scanner;

public class Ejercicio12 {
    public static void main(String[] args) {
        System.out.println("Dame el precio normal del artículo");
        double precioNormal=new Scanner(System.in).nextDouble();
        System.out.println("Dime el porcentaje de rebaja:");
        double porcentajeRebaja=new Scanner(System.in).nextDouble();

        double descuento=(precioNormal*porcentajeRebaja)/100;
        double precioFinal=precioNormal-descuento;

        System.out.println("El precio normal del artículo: " + precioNormal + " € ");
        System.out.println("Porcentaje de rebaja aplicado: " + porcentajeRebaja + " % ");
        System.out.println("Descuento aplicado: " + descuento + " € ");
        System.out.println("Precio final del artículo: " + precioFinal);


    }
}
