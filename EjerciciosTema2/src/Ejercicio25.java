import java.io.File;
import java.util.Scanner;

public class Ejercicio25 {
    public static void main(String[] args) {
        File archivo = new File("frases.txt");
        try {
            Scanner sc = new Scanner(archivo);
            String linea1= sc.nextLine();
            String linea2= sc.nextLine();
            System.out.println("Primera línea leída: " + linea1);
            System.out.println("Segunda línea leída: " + linea2);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
