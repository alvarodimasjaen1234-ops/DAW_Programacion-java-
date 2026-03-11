package Ejercicios;

import java.io.File;
import java.util.Scanner;

public class ejercicio20 {
    public static void main(String[] args) {
        System.out.println("Introduce la ruta de un directorio");
        String ruta=new Scanner(System.in).nextLine();
        File directorio=new File(ruta);
        if (!directorio.isDirectory()){
            System.out.println("Debe de introducir la ruta de una carpeta");
        }else {
            File [] listado=directorio.listFiles();
            for (int i =0; i <listado.length ; i++) {
                if (!listado[i].isDirectory()){
                    System.out.println(listado[i].getName() + ": " + listado[i].length()+ " bytes");
                }
            }
        }
    }
}
