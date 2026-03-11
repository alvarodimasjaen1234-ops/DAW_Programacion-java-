package repaso;

import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

public class ejercicio24 {
    public static void main(String[] args) {
        System.out.println("Introduce una frase");
        String frase1=new Scanner(System.in).nextLine();
        System.out.println("Introduce otra frase");
        String frase2=new Scanner(System.in).nextLine();

        try {
            PrintWriter printWriter=new PrintWriter("frases.txt");
            printWriter.println(frase1);
            printWriter.println(frase2);
            printWriter.close();
        } catch (FileNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }
}
