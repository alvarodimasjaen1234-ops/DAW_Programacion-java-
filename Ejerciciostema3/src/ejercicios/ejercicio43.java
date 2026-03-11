package ejercicios;

import java.util.Scanner;

public class ejercicio43 {
    public static void main(String[] args) {
        System.out.println("Introduce 10 notas");
        double suma=0;
        for (int i = 0; i <10 ; i++) {
            double nota=new Scanner(System.in).nextDouble();
            if (nota<0 || nota>10){
                System.out.println("Introduce otra nota");
                nota=new Scanner(System.in).nextDouble();
            }
            suma+=nota;
        }
        double media=suma/10;
        System.out.println("La nota media es: " + media);
    }
}
