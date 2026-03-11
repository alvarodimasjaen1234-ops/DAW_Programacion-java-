package ejercicios;

import java.util.Scanner;

public class ejericicio35 {
    public static void main(String[] args) {
        System.out.println("Introduce un número por pantalla");
        int num=new Scanner(System.in).nextInt();

        boolean esPrimo=true;
        System.out.println("Los números son:");

        for (int i = 2; i <=num; i++) {
            if (num%i==0){
                System.out.println(i);
                esPrimo=false;
            }
        }
        if (!esPrimo){
            System.out.println("No es Primo");
        }else {
            System.out.println("Es primo");
        }
    }
}
