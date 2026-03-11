import java.util.Scanner;

public class Ejercicio03 {
    public static void main(String[] args){
        //Introducimos los números en la pantalla
        System.out.println("Introduce dos números enteros:");
        int precioArticulo=new Scanner(System.in).nextInt();
        int precioReabajas=new Scanner(System.in).nextInt();

        int totalRebajado= precioArticulo - precioReabajas/100;
        System.out.println("El artículo ha sido rebajado un: " + totalRebajado + "%");

    }
}
