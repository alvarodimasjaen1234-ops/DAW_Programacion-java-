package ejerciciosrepasotema2y3;

import java.util.Scanner;

public class ejercicio28 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Introduce un número");
        int num=sc.nextInt();

        String binario=Integer.toBinaryString(num);

        System.out.println("El número " + num + " pasado a binario es: " + binario);
    }
}
