package Ejercicios;

import java.util.*;

public class ejercicio13 {
    public static void main(String[] args) {
        List<Integer> lista=new ArrayList<>();
        Random random=new Random();
        for (int i =0; i <50 ; i++) {
            lista.add(random.nextInt(0,100));
        }
        System.out.println(lista);
        Collections.sort(lista);
        System.out.println("Lista ordenada");
        System.out.println(lista);
    }
}
