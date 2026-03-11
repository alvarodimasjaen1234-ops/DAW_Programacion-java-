package ejerciciosrepasotema2y3;

import java.util.Scanner;

public class ejercicio29 {
    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);

        System.out.println("Escribe un número");
        String texto=sc.nextLine();

        try {
            int num1=Integer.parseInt(texto);
            System.out.println("El número " + num1 + " es válido");
        } catch (NumberFormatException e) {
            System.out.println(texto + " no es válido");
        }

        sc.close();
    }
}
