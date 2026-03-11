package ejercicios;

import java.io.*;
import java.util.Scanner;

public class Ejercicio1 {
    public static void main(String[] args) {
        System.out.println("Elige una opción: \n" +
                "1) Escribir dos frases en un archivo\n" +
                "2)Leer dos frases del archivo\n");
        String opcion=new Scanner(System.in).nextLine();
        File archivo=new File("frases.txt");
        try {
            switch (opcion){
                case "1":
                    PrintWriter texto=null;
                    try {
                        texto=new PrintWriter(archivo);
                    } catch (FileNotFoundException e) {
                            System.out.println(e.getMessage());
                    }
                    System.out.println("Introduce una frase");
                    String frase1=new Scanner(System.in).nextLine();
                    texto.write(frase1 + "\n");
                    System.out.println("Introduce otra frase");
                    String frase2=new Scanner(System.in).nextLine();
                    texto.write(frase2);
                    texto.close();
                    break;
                case "2":
                    Scanner scanner=new Scanner(archivo);
                    System.out.println(scanner.nextLine());
                    System.out.println(scanner.nextLine());
                    break;
                default:
                    System.out.println("Opción incorrecta");
            }
        } catch (FileNotFoundException e){
            System.out.println(e.getMessage());
        }
    }
}
