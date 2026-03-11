import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Ejercicio1 {
    public static void main(String[] args) {
        String ruta="index.html";
        File archivo = new File(ruta);

        //Creo el scanner
        try {
            Scanner scanner=new Scanner(archivo);
            System.out.println("EL título de la web es: " + scanner);
            StringBuilder stringBuilder=new StringBuilder();

        } catch (FileNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }
}
