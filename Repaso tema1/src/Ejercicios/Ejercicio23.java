package Ejercicios;

import java.util.Scanner;

public class Ejercicio23 {
    public static void main(String[] args){
        System.out.println("Dime tus tres notas:");
        //creamos las notas
        int nota1=new Scanner(System.in).nextInt();
        int nota2=new Scanner(System.in).nextInt();
        int nota3=new Scanner(System.in).nextInt();
        double media=(nota1*nota2*nota3/3);
        System.out.println("La media es: " + media );
        boolean notaFinal= media>5;
        System.out.println("La media sale: " + notaFinal);

    }
}
