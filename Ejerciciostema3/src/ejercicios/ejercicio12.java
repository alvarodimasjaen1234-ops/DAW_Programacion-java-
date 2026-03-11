package ejercicios;

import java.util.Scanner;

public class ejercicio12 {
    public static void main(String[] args) {
        System.out.println("Introduce un número positivo");
        int numero =new Scanner(System.in).nextInt();
        double S =1;
        double A= 1;

        S=1.0/2* (A+numero/A);
        while (Math.abs(S-A)>=0.000001){
            A=S;
            S = 1.0/2* (A + numero/A);
        }
        System.out.println("La raíz aproximada de " + numero + " es " + S);
    }
}
