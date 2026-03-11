package ejercicios;

import java.util.Scanner;

public class Ejercicio48 {
    public static void main(String[] args){
        String letras = "TRWAGMYPDXBNJZSQVHCKET";


        System.out.println("Introduce tu número de dni (sin la letra): ");
        //Entrada de usuario
        int dni = new Scanner(System.in).nextInt();

        char letra = letras.charAt(dni % 23);
        System.out.println("La letra correspondiente a tu DNI es: " + letras);

    }
}
