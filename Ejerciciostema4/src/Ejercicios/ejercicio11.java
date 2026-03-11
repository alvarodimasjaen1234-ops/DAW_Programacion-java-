package Ejercicios;

import java.util.ArrayList;
import java.util.List;

public class ejercicio11 {
    public static void main(String[] args) {
        List<String> lista=new ArrayList<>();
        lista.add("perro");
        lista.add("gato");
        lista.add("iniesta");
        lista.add("oscargay");
        lista.add("ratón");
        int max=lista.get(0).length();
        String palabra= lista.get(0);
        for (int i =0; i < lista.size() ; i++) {
            if (lista.get(i).length() > max) {
                max=lista.get(i).length();
                palabra=lista.get(i);
            }
        }
        System.out.println("La palabra de mayor longitud es: " + palabra);
    }
}
