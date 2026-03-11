package ejercicios;

import java.util.Scanner;
import java.util.StringTokenizer;

public class ejercicio11 {
    public static void main(String[] args) {
        //creamos el separador
        String separador=" ";

        //Le pedimos al usuario que escriba una frase
        System.out.println("Escribe una frase");
        String frase=new Scanner(System.in).nextLine();

        //creo el objeto stringtokenizer
        StringTokenizer stringTokenizer=new StringTokenizer(frase, separador);

        int contador=0;

        while (stringTokenizer.hasMoreTokens()){

            String f1=stringTokenizer.nextToken();

            contador++;

            System.out.println(f1);

        }
        System.out.println("El número total de palabras encontradas son: " + contador);
    }
}
