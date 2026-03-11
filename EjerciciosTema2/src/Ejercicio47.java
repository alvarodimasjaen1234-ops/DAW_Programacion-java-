import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class Ejercicio47 {
    public static void main(String[] args) {
        //Introduzco la ruta del archivo para luego poder abrirlo
        System.out.println("Dime una ruta de un archivo");
        String ruta=new Scanner(System.in).nextLine();
        File archivo = new File(ruta);
        //Abro el archivo
        Desktop desktop = Desktop.getDesktop();
        try {
            desktop.open(archivo);
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
