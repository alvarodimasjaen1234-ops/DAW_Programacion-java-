package ejercicios;

import java.io.*;
import java.util.Scanner;

public class ejercicio3 {
    public static void main(String[] args) {
        String nombre;
        int puntuacion;
        System.out.println("Introduce tu nombre");
        nombre=new Scanner(System.in).nextLine();
        System.out.println("Introduce tu puntuación");
        puntuacion=new Scanner(System.in).nextInt();

        try {
            //le paso el file reader para leer el archivo
            File file=new File("records.txt");
            FileReader fileReader=new FileReader(file);
            BufferedReader bufferedReader=new BufferedReader(fileReader);
            PrintWriter printWriter=new PrintWriter("records.txt");
            printWriter.write(nombre);
            printWriter.write(puntuacion);
            bufferedReader.close();
            printWriter.close();

        } catch (FileNotFoundException e) {
            System.out.println(e.getMessage());
        }catch (IOException e){
            System.out.println(e.getMessage());
        }
    }
}
