package ejercicios;

import java.util.Scanner;

public class ejercicio35c {
    public static void main(String[] args) {
        System.out.println("Introduce un número");
        int num=new Scanner(System.in).nextInt();

        boolean esPrimo=true;

        for (int i = 2; i <num ; i++) {
            if (num%i==0){
                System.out.println(i);
                esPrimo=false;
            }

        }
        if (esPrimo){
            System.out.println("Es primo");
        }else {
            System.out.println("No es primo");
        }
    }
}
