import java.io.File;
import java.util.Scanner;

public class Ejercicio21 {
    public static void main(String[] args) {
        System.out.println("Dime la ruta por teclado");
        String ruta=new Scanner(System.in).nextLine();

        File  archivo =new File(ruta);

        long tamaño=archivo.length();

        boolean existe=archivo.exists();
        boolean directorio=archivo.isDirectory();

        if (directorio==true){
            File[] infoArchivo= archivo.listFiles();
            System.out.println("La ruta introducida es: " + infoArchivo);
        }else{
            System.out.println("Error");

        }


    }
}


