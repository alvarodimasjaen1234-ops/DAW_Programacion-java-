package Ejercicios;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class ejercicio37 {
    public static void main(String[] args) {
        Map<String,Integer> datos=new HashMap<>();
        datos.put("Iniesta",645825212);
        datos.put("Jose",669555588);
        datos.put("Xabi",744142514);

        boolean repetir=true;


        String opcion="0";

        while (!opcion.equals("5")) {
            System.out.println("1.-Añadir entrada:");
            System.out.println("2.- Consultar teléfono");
            System.out.println("3.- Mostrar listado");
            System.out.println("4.- Salir");
            String respuesta=new Scanner(System.in).nextLine();
        }



    }
}
