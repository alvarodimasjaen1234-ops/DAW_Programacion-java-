package ejerciciosrepasotema2y3;

import java.util.Scanner;

public class ejercicio11 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Introduce una dirección de correo.");
        String correo=sc.nextLine();

        int posicionArroba=correo.indexOf("@");

        String usuario=correo.substring(0,posicionArroba);
        String dominio=correo.substring(posicionArroba +1);

        System.out.println("Usuario: " + usuario);
        System.out.println("Dominio: " + dominio);

        sc.close();
    }
}
