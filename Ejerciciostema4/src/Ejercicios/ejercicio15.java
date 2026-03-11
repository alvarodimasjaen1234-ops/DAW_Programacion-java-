package Ejercicios;

import java.util.Scanner;

public class ejercicio15 {
    public static void main(String[] args) {
        int [] letras={'T','R','W','A','G','M','Y','F','P','D','X','B','N','J','Z','S','Q','V','H','L','C','K','E'};
        System.out.println("Introduce tu número de dni");
        int numDni=new Scanner(System.in).nextInt();
        int resto=numDni%23;
        System.out.println("La letra de tu dni es: " + (char)letras[resto]);
    }
}
