package ejerciciosrepasotema2y3;

import java.text.NumberFormat;
import java.util.Scanner;

public class ejercicio23 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Introduce un número");
        double num= sc.nextDouble();

        double raiz=Math.sqrt(num);

        NumberFormat formato=NumberFormat.getInstance();
        formato.setMinimumFractionDigits(0);
        formato.setMaximumFractionDigits(4);

        System.out.println("La raíz cuadrada es: " + formato.format(raiz));

        sc.close();
    }
}
