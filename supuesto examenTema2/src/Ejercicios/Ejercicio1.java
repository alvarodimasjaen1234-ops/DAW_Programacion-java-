package Ejercicios;

import java.util.Scanner;

public class Ejercicio1 {
    public static void main(String[] args) {
        //Primero pido al usuario que introduzca un ISBN
        System.out.println("Introduce un ISBN (código de 13 dígitos):");
        String isbn = new Scanner(System.in).nextLine();
        //extraigo el identificador (3 primeros caracteres)
        String identificador= isbn.substring(0,3);
        //si no tiene 13 carácteres mostrar mensaje de error
        if (isbn.length() != 13) {
            System.out.println("Error");

        } else if (isbn.length() ==3){


        }if (identificador.equals("978") || identificador.equals("979")){
            System.out.println("El ISBN tiene 13 caracteres y el identificador " + identificador + "es válido.");

    }else {
            //si no es válido (No es 978 y no es 979)
            System.out.println("Error, Identificador de ISBN no válido.");
        }
    }
}