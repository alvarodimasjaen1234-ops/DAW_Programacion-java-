package Ejercicios;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ejercicio1repaso {
    public static void main(String[] args) {
        List<Integer> lista=new ArrayList<>();

        System.out.println("Introduce un número n");
        int num=new Scanner(System.in).nextInt();

        for (int i =1; i <num ; i++) {
            lista.add(i);

        }
    }
}
