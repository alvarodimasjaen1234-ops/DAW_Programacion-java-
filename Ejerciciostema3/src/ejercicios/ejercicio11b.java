package ejercicios;

import java.util.Scanner;
import java.util.StringTokenizer;

public class ejercicio11b {
    public static void main(String[] args) {
        String separador=" ";

        System.out.println("Introduce una frase");
        String frase=new Scanner(System.in).nextLine();

        //creo stringTokenizer
        StringTokenizer stringTokenizer=new StringTokenizer(frase,separador);

        int contador=0;

        while (stringTokenizer.hasMoreTokens()){
            String f1=stringTokenizer.nextToken();
            contador++;
            System.out.println(f1);
        }
        System.out.println("El número total de palabras encontradas son: " + contador);
    }
}
