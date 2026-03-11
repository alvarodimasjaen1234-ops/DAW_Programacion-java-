package ejerciciosrepasotema2y3;

import java.util.Scanner;

public class ejercicio16 {
    public static void main(String[] args) {
        System.out.println("Introduce un número (A)");
        int num1=new Scanner(System.in).nextInt();

        System.out.println("Introduce un número (B)");
        int num2=new Scanner(System.in).nextInt();

        int potencia= (int) Math.pow(num1,num2);

        System.out.println("El resultado de la potencia de A elevado a B es: " + potencia);
    }
}
