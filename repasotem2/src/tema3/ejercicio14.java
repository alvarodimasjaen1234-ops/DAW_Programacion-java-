package tema3;

import java.io.*;
import java.util.Scanner;

public class ejercicio14 {
    public static void main(String[] args) {
        String dni, nombre, direccion, tlf;
        PrintWriter printWriter;
        BufferedReader bufferedReader;
        FileReader fileReader;
        String opcion = "0";
        while (!opcion.equals("3")) {
            System.out.println("Selecciona una opción:\n" +
                    "1. Añadir nuevo alumno\n" +
                    "2. Ver los datos de un alumno\n" +
                    "3. Salir");
            opcion = new Scanner(System.in).nextLine();
            switch (opcion) {
                case "1" -> {
                    System.out.println("Dni: ");
                    dni = new Scanner(System.in).nextLine();
                    System.out.println("Nombre: ");
                    nombre = new Scanner(System.in).nextLine();
                    System.out.println("Dirección: ");
                    direccion = new Scanner(System.in).nextLine();
                    System.out.println("Teléfono: ");
                    tlf = new Scanner(System.in).nextLine();
                    try {
                        printWriter = new PrintWriter(new File(dni + ".txt"));
                        printWriter.write(nombre + "\n");
                        printWriter.write(direccion + "\n");
                        printWriter.write(tlf + "\n");
                        printWriter.close();
                    } catch (FileNotFoundException e) {
                        System.out.println(e.getMessage());
                    }

                }
                case "2" -> {
                    //podría crear un File con la ruta sólo para comprobar
                    //que existe y si no,mostrar un mensaje de error y que
                    //no salte una excepción.El File sólo serviría para eso
                    System.out.println("Introduce el dni: ");
                    dni = new Scanner(System.in).nextLine();
                    try {
                        fileReader = new FileReader(dni + ".txt");
                        bufferedReader = new BufferedReader(fileReader);
                        String linea = "";
                        while (linea != null) {
                            linea = bufferedReader.readLine();
                            if (linea != null) {
                                System.out.println(linea);
                            }
                        }
                        bufferedReader.close();
                    } catch (FileNotFoundException e) {
                        System.out.println(e.getMessage());
                    } catch (IOException e) {
                        System.out.println(e.getMessage());
                    }
                }
                case "3" -> System.out.println("Ha elegido salir");
                default -> System.out.println("Opción incorrecta");
            }

        }
    }
}
