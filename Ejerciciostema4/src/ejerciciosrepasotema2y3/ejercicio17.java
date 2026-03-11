package ejerciciosrepasotema2y3;

import java.util.Scanner;

public class ejercicio17 {
    public static void main(String[] args) {
        System.out.println("Introduce un número");
        int num1=new Scanner(System.in).nextInt();

        int raiz=(int) Math.sqrt(num1);

        if (raiz!=0) {
            System.out.println("La raíz es " + raiz);
        }else {
            System.out.println("No se puede hacer la raíz de un número negativo");
        }
    }
}
