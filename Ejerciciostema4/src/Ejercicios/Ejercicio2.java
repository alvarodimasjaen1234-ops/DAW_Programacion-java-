package Ejercicios;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Ejercicio2 {
    public static void main(String[] args) {
        List<String> list=new ArrayList<>();
        boolean repetir=true;

        while (repetir){
            System.out.println("Elige una opción: \n" +
                    "1)Añadir mensaje \n " +
                    "2)Consultar tamaño \n " +
                    "3) Consultar mensaje \n" +
                    "4) Comrpobar mensaje \n " +
                    "5) Consultar todos los mensajes \n " +
                    "6) Borrar todo");
            int opcion=new Scanner(System.in).nextInt();
            switch (opcion){
                case 1:
                    System.out.println("Escribe un mensaje para guardarlo en la lista");
                    String mensaje=new Scanner(System.in).nextLine();
                    list.add(mensaje);
                    break;
                case 2:
                    System.out.println("El número de mensajes que hay es: " + list.size());
                    break;
                case 3:
                    if (list.isEmpty()){
                        System.out.println("No hay mensajes");
                        break;
                    }else{
                        System.out.println("Dime el número del mensaje que se desea consultar");
                        int numero=new Scanner(System.in).nextInt();
                        break;

                    }
                case 4:
                    System.out.println("Escribe un mensaje");
                    String mensaje1=new Scanner(System.in).nextLine();
                    if (list.contains(mensaje1)){
                        System.out.println("La posición es: " + list.indexOf(mensaje1));
                        break;
                    }
                case 5:
                    System.out.println("Los mensajes que hay en la lista son: " + list.size());
                    break;

                case 6:
                    list.clear();
                    break;

            }

        }
    }
}
