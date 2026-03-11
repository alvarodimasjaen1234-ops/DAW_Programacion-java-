package Ejercicios;

import java.util.Scanner;

public class ejercicio17 {
    public static void main(String[] args) {
        int [] numeros={2,9,4,5,6,1,2,3,45,2,1,2,65,3,2,6,1,2,3,5,2,2,6,67,11,67,3,2,1,7,8,5,3,27,8,93,1,6};
        System.out.println("Escribe un número");
        int num=new Scanner(System.in).nextInt();
        int veces=0;
        for (int numero: numeros){
            if (numero == num) {
                veces++;
            }
        }
        if (veces != 0) {
            System.out.println("El número aparace en la lista " + veces + " veces");
        }else {
            System.out.println("El número no aparace en la lista");
        }
    }
}
