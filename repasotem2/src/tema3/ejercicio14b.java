package tema3;

import java.io.*;
import java.util.Scanner;

public class ejercicio14b {
    public static void main(String[] args) {
        //creo los datos del alumno
        String dni;
        String nombre;
        String direccion;
        PrintWriter printWriter;
        BufferedReader bufferedReader;
        FileReader fileReader;
        String opcion="0";
        while (!opcion.equals("3")) {
            System.out.println("1. Añadir nuevo alumno\n" +
                    "2. Ver los datos del alumno\n" +
                    "3. Salir");
            opcion=new Scanner(System.in).nextLine();
            if (opcion.equals("1")) {
                System.out.println("Dni");
                dni=new Scanner(System.in).nextLine();
                System.out.println("nombre");
                nombre=new Scanner(System.in).nextLine();
                System.out.println("direccion");
                direccion=new Scanner(System.in).nextLine();
                try {
                    printWriter=new PrintWriter(new File(dni + ".txt"));
                    printWriter.write(nombre + "\n");
                    printWriter.write(direccion + "\n");
                    printWriter.close();
                } catch (FileNotFoundException e) {
                    System.out.println(e.getMessage());
                }
                
            } else if (opcion.equals("2")) {
                
            }
        }
    }
}
