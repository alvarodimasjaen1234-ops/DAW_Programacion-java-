package ejercicios;

import java.util.Random;
import java.util.Scanner;

public class ejercicio44 {
    public static void main(String[] args) {
        System.out.println("Introduce un número");
        int n=new Scanner(System.in).nextInt();
        Random random=new Random();
        for (int i = 0; i < n; i++) {
            String palabra="";
            for (int j = 0; j < 4; j++) {
                palabra+=random.nextInt(0,10);
            }
            for (int j = 0; j < 3; j++) {
                palabra+="a";
            }
            System.out.println(palabra);
        }
    }
}
