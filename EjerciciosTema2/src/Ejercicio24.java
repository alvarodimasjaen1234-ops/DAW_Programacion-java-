

import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

public class Ejercicio24 {
    public static void main(String[] args) {
        System.out.println("Dime dos frases");
        String frase1 = new Scanner(System.in).nextLine();
        String frase2 = new Scanner(System.in).nextLine();
        try {
            PrintWriter objeto = new PrintWriter("frases.txt");
            objeto.println(frase1);
            objeto.println(frase2);
            objeto.close();
            System.out.println("Las frases se han guardado correctamente: ");
        } catch (FileNotFoundException e) {
            System.out.println("ERROR" + e.getMessage());

        }
    }
}