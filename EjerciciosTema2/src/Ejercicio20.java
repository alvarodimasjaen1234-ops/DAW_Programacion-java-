import java.io.File;
import java.util.Scanner;

public class Ejercicio20 {
    public static void main(String[] args) {
        final String SI="SI";

        System.out.println("Dime la ruta del archivo");
        String ruta=new Scanner(System.in).nextLine();

       File  archivo =new File(ruta);

       long tamaño=archivo.length();

       boolean existe=archivo.exists();
       boolean directorio=archivo.isDirectory();

       if (existe==true && directorio==true){
           System.out.println("La ruta del directorio es: " + archivo);
        } else if (existe==true && directorio==false) {
           System.out.println("La ruta introducia es un archivo de tamaño:" + tamaño + "bytes. ¿Desea borrarlo?(SI/No)");
           String confirmacion=new Scanner(System.in).nextLine();

           if (SI.equals(confirmacion)){
               boolean borrado=archivo.delete();

               if (borrado==true){
                   System.out.println("El archivo se ha borrado correctamente");

               }else {
                   System.out.println("No se ha eliminado");
               }
           }

       }

    }
}
