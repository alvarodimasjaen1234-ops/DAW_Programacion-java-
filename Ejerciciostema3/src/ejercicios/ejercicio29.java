package ejercicios;

import java.util.Scanner;

public class ejercicio29 {
    public static void main(String[] args) {
        final String PASSWORD = "contraseña";
        String palabra = " ";
        int cont = 5;

        while (!palabra.equalsIgnoreCase(PASSWORD) && cont!=0){
            System.out.println("Intenta adivinar la palabra: (numero de intentos: " + (cont) + ")");
            palabra = new Scanner(System.in).nextLine();
            cont--;
            if (!palabra.equalsIgnoreCase(PASSWORD)){
                System.out.println("Contraseña erronea");
            }else {
                System.out.println("CONTRASEÑA CORRECTA");
            }

        }
    }
}
