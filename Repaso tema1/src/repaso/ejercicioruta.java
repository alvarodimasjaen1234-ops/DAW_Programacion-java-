package repaso;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class ejercicioruta {
    public static void main(String[] args) {
        String ruta="index.html";
        File archivo = new File(ruta);

        //Creo el scanner
        try {
            Scanner scanner=new Scanner(archivo);
            String primeraLinea=scanner.nextLine();
            System.out.println("EL título de la web es: " + primeraLinea);
            //StringBuilder stringBuilder=new StringBuilder();
            scanner.close();
        } catch (FileNotFoundException e) {
            System.out.println(e.getMessage());
        }


    }
}

