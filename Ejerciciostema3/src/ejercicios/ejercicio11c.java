package ejercicios;

import java.util.Scanner;
import java.util.StringTokenizer;

public class ejercicio11c {
    public static void main(String[] args) {
        String separador=" ";

        System.out.println("Escribe una frase");
        String respuesta=new Scanner(System.in).nextLine();

        StringTokenizer stringTokenizer=new StringTokenizer(respuesta,separador);

        int contador=0;

        while (stringTokenizer.hasMoreTokens()){
            String f1=stringTokenizer.nextToken();
            contador++;
            System.out.println(f1);
        }
        System.out.println("El número total de palabras es: " + contador);

    }
}
