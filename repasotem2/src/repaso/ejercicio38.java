package repaso;

import java.util.Scanner;

public class ejercicio38 {
    public static void main(String[] args) {
        int a;
        int b;
        int c;
        System.out.println("Introduce el coeficiente a de la ecuación");
        a = new Scanner(System.in).nextInt();
        System.out.println("Introduce el coeficiente b de la ecuación");
        b = new Scanner(System.in).nextInt();
        System.out.println("Introduce el coeficiente c de la ecuación");
        c = new Scanner(System.in).nextInt();

        double disc = b*b-4*a*c;
        if(disc>0){
            double sol1 = (-b+Math.sqrt(disc))/(2*a);
            double sol2 = (-b-Math.sqrt(disc))/(2*a);
            System.out.println("Las soluciones son: " + sol1 + " y " + sol2);
        }else if(disc==0){
            System.out.println("La solución es: " + -b/(2*a));
        }else{
            System.out.println("La ecuación no tiene solución");
        }
    }
}
