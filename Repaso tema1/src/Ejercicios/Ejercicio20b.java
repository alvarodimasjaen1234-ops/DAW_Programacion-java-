package Ejercicios;

import java.util.Scanner;

public class Ejercicio20b {
    public static void main(String[] args){
        System.out.println("Dime la primera nota: ");
        double nota1=new Scanner(System.in).nextDouble();
        System.out.println("Dime la primera nota: ");
        double nota2=new Scanner(System.in).nextDouble();
        System.out.println("Dime la primera nota: ");
        double nota3=new Scanner(System.in).nextDouble();

        double media= (nota1+nota2+nota3)/3;
        System.out.println("La media del alumno sale aprobada : " + (media>=5));
    }
}
