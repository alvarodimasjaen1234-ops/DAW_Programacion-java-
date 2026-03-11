package ejerciciosrepasotema2y3;

import java.util.Scanner;

public class ejercicio11b {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Introduce un correo");
        String correo=sc.nextLine();

        int posicionArroba=correo.indexOf("@");

        String usuario=correo.substring(0,posicionArroba);
        String dominio=correo.substring(posicionArroba +1);

        System.out.println("Usuario: " + usuario);
        System.out.println("Dominio: " + dominio);
    }
}
