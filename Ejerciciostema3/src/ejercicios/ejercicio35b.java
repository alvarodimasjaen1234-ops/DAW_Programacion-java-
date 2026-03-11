package ejercicios;

import java.util.Scanner;

public class ejercicio35b {
    public static void main(String[] args) {
        System.out.println("Introduce un número");
        int num=new Scanner(System.in).nextInt();

        boolean esPrimo=true;
        System.out.println("Los números son:");
        for (int i = 2; i <num && esPrimo ; i++) {
            if (num%i==0){
                System.out.println(i);
                esPrimo=false;
            }

        }
        if (!esPrimo){
            System.out.println("No es PRIMO");
        }else {
            System.out.println("ES PRIMO");
        }
    }
}
