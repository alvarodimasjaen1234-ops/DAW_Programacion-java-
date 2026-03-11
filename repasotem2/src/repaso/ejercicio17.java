package repaso;

import java.util.Scanner;

public class ejercicio17 {
    public static void main(String[] args) {
        final String DOMINIO_COM = ".com";
        final String DOMINIO_ES = ".es";
        String nombre;
        String dominio;
        String correo;

        System.out.println("¿Cuál es tu nombre?");
        nombre = new Scanner(System.in).nextLine();
        System.out.println("¿Cuál es tu dominio?");
        dominio = new Scanner(System.in).nextLine();
        if(dominio.endsWith(DOMINIO_COM) || dominio.endsWith(DOMINIO_ES)){
            correo = nombre + "@" + dominio;
            System.out.println("Tu correo es: " + correo);
        }else{
            System.out.println("El dominio no es correcto");
        }
    }
}
