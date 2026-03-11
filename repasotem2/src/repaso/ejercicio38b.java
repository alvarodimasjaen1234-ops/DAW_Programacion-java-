package repaso;

import java.util.Scanner;

public class ejercicio38b {
    public static void main(String[] args) {
        int a;
        int b;
        int c;
        System.out.println("Introduce el primer coecifiente a");
        a=new Scanner(System.in).nextInt();
        System.out.println("Introduce el primer coecifiente b");
        b=new Scanner(System.in).nextInt();
        System.out.println("Introduce el primer coecifiente c");
        c=new Scanner(System.in).nextInt();

        double disc=b*b-4*a*c;
        if (disc>0){
            double sol1=(-b * Math.sqrt(disc)/2);
            double sol2=(-b * Math.sqrt(disc)/2);
            System.out.println("Las soluciones son: " + sol1 + " y " + sol2);
        } else if (disc==0) {
            System.out.println("La solución es " + -b/(2*a));
        }else {
            System.out.println("La ecuación no tiene solución");
        }
    }
}
