package repaso;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class ejercicio25b {
    public static void main(String[] args) {
        File file=new File("frases.txt");
        try {
            Scanner scanner=new Scanner(file);
            String linea1=scanner.nextLine();
            String linea2=scanner.nextLine();
            System.out.println(linea1 + "\n" + linea2);
            scanner.close();

        } catch (FileNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }
}
