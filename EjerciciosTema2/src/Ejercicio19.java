import java.io.File;
import java.util.Scanner;

public class Ejercicio19 {
    public static void main(String[] args) {
        System.out.println("Dime la ruta del archivo");
        String ruta= new Scanner(System.in).nextLine();

        File archivo= new File(ruta);



        if (archivo.exists()&& archivo.isFile()){
            long bytes = archivo.length();
            double megabytes= bytes / (1024.0*1024.0);

            System.out.println("El archivo ocupa");
            System.out.println(bytes + " bytes");
            System.out.println(megabytes + " megabytes");


        }else {
            System.out.println("El archivo no existe o la ruta no es válida");
        }


    }
}
