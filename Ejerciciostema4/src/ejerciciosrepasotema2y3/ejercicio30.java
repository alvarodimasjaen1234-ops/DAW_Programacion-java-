package ejerciciosrepasotema2y3;

import java.util.Scanner;

public class ejercicio30 {
    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);

        System.out.println("Escribe un número");
        String texto=sc.nextLine();

        try {
            int num1=Integer.parseInt(texto);

            //para contar cifras
            int cifras= texto.length();

            if (cifras < 4) {
                System.out.println("El número es pequeño. Su cuadrado es " + num1*num1);
            }else {
                System.out.println("Error, el número es más grande");
            }

        } catch (NumberFormatException e) {
            System.out.println(texto + " no es válido");
        }

        sc.close();

    }
}
