package Ejercicios;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ejercicio4b {
    public static void main(String[] args) {
        List<String> lista=new ArrayList<>();
        for (int i =0; i <10 ; i++) {
            System.out.println("Introduce una palabra");
            String palabra=new Scanner(System.in).nextLine();
            lista.add(palabra);
        }
        System.out.println("Palabras introducidas");
        for (int i =0; i < lista.size() ; i++) {
            System.out.println(lista.get(i));
        }
    }
}
