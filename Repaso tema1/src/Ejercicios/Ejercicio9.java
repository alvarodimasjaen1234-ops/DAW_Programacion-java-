package Ejercicios;

import java.util.Scanner;

public class Ejercicio9 {
    public static void main(String[] args){
        //Quiero saber cuanto vale f(0),f(1) y f(-2)
        System.out.println("Introduce cualquier número (0,1,2) para averiguar la funcion");
        int x=new Scanner(System.in).nextInt();

        double f=3.0*(x/2.0)*(x/2.0)*(x/2.0)/(x*x-x+3);
        System.out.println("f(" + x + ")= " + f);
    }
}
