package ejerciciosrepasotema2y3;

import java.util.Random;
import java.util.Scanner;

public class ejercicio51 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        Random random=new Random();

        int suma=0;
        boolean seguir=true;


        while (seguir) {
            System.out.println("Introduce un número");
            int num= sc.nextInt();

            suma+=num;

            //generamos el boolean aleatorio
            seguir= random.nextBoolean();
        }
        System.out.println("La suma de los número introducidos es: " + suma);
        sc.close();
    }
}
