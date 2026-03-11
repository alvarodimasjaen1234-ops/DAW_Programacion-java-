package ejercicios;

import java.util.Scanner;

public class ejercicio34b {
    public static void main(String[] args) {
        System.out.println("Introduce un número");
        int num=new Scanner(System.in).nextInt();

        System.out.println("Los divisores de " + num + "son");

        for (int i = 1; i <=num ; i++) {
            if (num%i==0){
                System.out.println(i);
            }
        }
    }
}
