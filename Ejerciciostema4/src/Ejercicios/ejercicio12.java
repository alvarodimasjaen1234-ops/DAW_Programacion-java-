package Ejercicios;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class ejercicio12 {
    public static void main(String[] args) {
        List<Integer> list=new ArrayList<>();
        Random random=new Random();
        for (int i =0; i <10 ; i++) {
            list.add(random.nextInt(0,101));
        }
        System.out.println(list);
        System.out.println("Introduce un número de 0 a 100 para ver si está en la lista");
        int num=new Scanner(System.in).nextInt();
        if (list.contains(num)) {
            System.out.println("El número " + num + " está en la lista");
        }else {
            System.out.println("El número " + num + " no está en la lista");
        }
    }
}
