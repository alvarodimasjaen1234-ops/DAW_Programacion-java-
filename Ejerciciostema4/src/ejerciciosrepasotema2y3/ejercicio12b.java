package ejerciciosrepasotema2y3;

import java.util.Scanner;

public class ejercicio12b {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Introduce dos números enteros separados por una coma");
        String texto= sc.nextLine();

        int posicionComa=texto.indexOf(",");

        String num1texto=texto.substring(0,posicionComa);
        String num2Texto=texto.substring(posicionComa + 1);

        int num1=Integer.parseInt(num1texto);
        int num2=Integer.parseInt(num2Texto);

        double media=(num1+num2)/2.0;

        System.out.println("La media es: " + media);

        sc.close();
    }
}
