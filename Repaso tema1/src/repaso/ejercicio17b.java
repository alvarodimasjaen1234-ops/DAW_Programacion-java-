package repaso;

import java.util.Scanner;

public class ejercicio17b {
    public static void main(String[] args) {
        System.out.println("Introduce un número (0,1,2) para calcular el valor de la función ");
        int x=new Scanner(System.in).nextInt();

        double f= 3.0*(x/2)*(x/2)*(x/2)/ (x*x-x+3);
        System.out.println("f("+ x + ") = " + f);
    }
}
