package repaso;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

public class ejercicio1corregido {
    public static void main(String[] args) {
        System.out.println("Elige la opción:\n" +
                "1) Escribir dos frases en un archivo\n" +
                "2) Leer dos frases del archivo");
        String opcion = new Scanner(System.in).nextLine();
        File archivo = new File("frases.txt");
        try{
            switch(opcion) {
                case "1":
                    PrintWriter pr = null;
                    try {
                        pr = new PrintWriter(archivo);
                    } catch (FileNotFoundException e) {
                        System.out.println(e.getMessage());
                    }
                    System.out.println("Introduce una frase");
                    String frase1 = new Scanner(System.in).nextLine();
                    pr.write(frase1 + "\n");
                    System.out.println("Introduce otra frase");
                    String frase2 = new Scanner(System.in).nextLine();
                    pr.write(frase2);
                    pr.close();
                    break;
                case "2":
                    if(!archivo.exists()){
                        System.out.println("Es necesario elegir la opción 1 antes. No existe el archivo aún");
                    }else{
                        Scanner sc = new Scanner(archivo);
                        System.out.println(sc.nextLine());
                        System.out.println(sc.nextLine());
                    }
                    break;
                default:
                    System.out.println("Opción incorrecta");
            }
        } catch (FileNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }
}
