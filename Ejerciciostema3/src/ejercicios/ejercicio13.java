package ejercicios;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.Reader;
import java.util.Scanner;

public class ejercicio13 {
    public static void main(String[] args) {
        //Le pido al usuario que introduzca la ruta del archivo
        System.out.println("Introduce la ruta del archivo");
        String ruta=new Scanner(System.in).nextLine();



        //creo un boolean para repetir
        boolean repetir=true;
        //le paso el file
        try {
            FileReader fileReader=new FileReader(ruta);
            //le paso el bufferreader para que lea el string
            BufferedReader bufferedReader=new BufferedReader(fileReader);
            while (repetir) {
                String leer= bufferedReader.readLine();

                if (leer==null){
                    repetir=false;
                }else {
                    System.out.println(leer);
                }
            }
        }catch (Exception e){
            System.out.println(e.getMessage());
        }



    }
}
