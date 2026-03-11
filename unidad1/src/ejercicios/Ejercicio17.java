package ejercicios;

import java.util.Scanner;

public class Ejercicio17 {
    public static void main(String[] args){
        System.out.println("introduce 1 numero(0,1 o -2)");

        int num1=new Scanner(System.in).nextInt();
        double resultado= (num1/2.0)*(num1/2.0)*(num1/2.0)*3/(num1*num1-num1+3);
        System.out.println("resultado de la funcion:"+resultado);
    }
}
