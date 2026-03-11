package repaso;

import java.util.Scanner;

public class ejercicio13 {
    public static void main(String[] args) {
        System.out.println("Escribe tu nombre");
        String nombre=new Scanner(System.in).nextLine();
        System.out.println("Tu nombre en mayúsculas es: " + nombre.toUpperCase());
        System.out.println("Tu nombre en minúsculas es: " + nombre.toLowerCase());
        System.out.println("Total de caracteres de tu nombre: " + nombre.length());
    }
}
