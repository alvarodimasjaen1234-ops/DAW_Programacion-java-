package Ejercicios;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class ejercicio39 {
    public static void main(String[] args) {
        Map<String,String>diccionario=new HashMap<>();
        diccionario.put("perro","dog");
        diccionario.put("casa","house");
        diccionario.put("coche","car");
        diccionario.put("muñeca","doll");
        diccionario.put("mesa","table");

        System.out.println("Introduce una palabra");
        String palabra=new Scanner(System.in).nextLine();
        String resultado=diccionario.getOrDefault(palabra, "Palabra no encontrada");
        System.out.println(resultado);
    }
}
