package ejercicios;

import java.util.Scanner;

public class ejercicio2 {
    public static void main(String[] args) {
        String num;
        System.out.println("Introduce un número cualquiera");
        num=new Scanner(System.in).nextLine();

        //a
        if (num != null) {
           double numero=Double.parseDouble(num);
            System.out.println("El número es válido");

        }
        //b
        if (num.length()==0) {
            System.out.println("El número es positivo");
        }else {
            System.out.println("El número es negativo");
        }
        //if (num.charAt(0)) {
            System.out.println();
        }



    }
//}
