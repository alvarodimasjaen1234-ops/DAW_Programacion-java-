package repaso;

import java.util.Scanner;

public class ejercicio15 {
    public static void main(String[] args) {
        final String clave="perro";
        String palabra;
        System.out.println("Introduce una contraseña");
        palabra=new Scanner(System.in).nextLine();
        if (palabra.equals(clave)){
            System.out.println("Contraseña correcta");
        }else {
            System.out.println("Contraseña incorrecta");
        }
    }
}
