package tema3;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class ejercicio13b {
    public static void main(String[] args) {
        System.out.println("Introduce la ruta");
        String ruta=new Scanner(System.in).nextLine();
        boolean repetir=true;
        try {
            FileReader fileReader=new FileReader(ruta);
            BufferedReader bufferedReader=new BufferedReader(fileReader);

            while (repetir) {
                String linea=bufferedReader.readLine();
                if (linea != null) {
                    System.out.println(linea);
                }else {
                    repetir=false;
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println(e.getMessage());
        }catch (IOException e){
            System.out.println(e.getMessage());
        }
    }
}
