package ejercicios;

import java.util.Scanner;

public class Ejercicio23 {
    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);

        System.out.println("La primera nota es");
        int nota1=new Scanner(System.in).nextInt();

        System.out.println("La segunda nota es");
        int nota2=new Scanner(System.in).nextInt();

        System.out.println("La tercera nota es");
        int nota3=new Scanner(System.in).nextInt();

        double total= (nota1 + nota2 + nota3) / 3.0;
        System.out.println("La media final de la nota es " + total);

        if (total>= 5){
            System.out.println("Has aprobado");
        } else {
            System.out.println("Has suspendido");
        }
    }
}
