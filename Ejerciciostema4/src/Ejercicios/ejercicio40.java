package Ejercicios;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class ejercicio40 {
    public static void main(String[] args) {
        Map<String,Integer> acceso=new HashMap<>();
        acceso.put("Pepe",9385);
        acceso.put("Manuel",1234);
        acceso.put("Ana", 1085);

        System.out.println("Introduce el nombre del usuario");
        String nombre=new Scanner(System.in).nextLine();
        System.out.println("Introduce el pin del usuario");
        int pin=new Scanner(System.in).nextInt();
        if (acceso.containsKey(nombre) && acceso.get(nombre) == pin) {
            System.out.println("Acceso permitido");
        }else {
            System.out.println("Usuario/Pin incorrecto");
        }




    }
}
