package ejercicios;

import java.util.*;
public class Ejercicio12 {
    public static void main(String[] args){
        System.out.println("Dime el precio normal");
        double precio_normal=new Scanner(System.in).nextDouble();
        System.out.println("Porcentaje de rebaja aplicado");
        double rebaja_aplicado=new Scanner(System.in).nextDouble();
        System.out.println("Precio normal del artículo " + precio_normal + "euros");
        System.out.println(" Porcentaja de reabaja aplicada " + rebaja_aplicado + "%");
        rebaja_aplicado = rebaja_aplicado/100 * precio_normal;
        System.out.println(" Descuento aplicado " + rebaja_aplicado);
        precio_normal= precio_normal-rebaja_aplicado;
        System.out.println("Precio final del artículo " + precio_normal);
    }
}
