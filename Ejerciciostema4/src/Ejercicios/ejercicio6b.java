package Ejercicios;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ejercicio6b {
    public static void main(String[] args) {
        List<Integer> lista=new ArrayList<>();
        for (int i =0; i <10 ; i++) {
            System.out.println("Introduce un número");
            int num=new Scanner(System.in).nextInt();
            lista.add(num);
        }
        int min= lista.get(0);
        int max= lista.get(0);
        for (int i =1; i < lista.size() ; i++) {
            if (lista.get(i) < min) {
                min=lista.get(i);
            }
            if (lista.get(i) > max) {
                max= lista.get(i);
            }
        }
        System.out.println("Máximo: " + max);
        System.out.println("Mínimo: " + min);
    }
}
