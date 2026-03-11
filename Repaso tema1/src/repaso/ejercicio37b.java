package repaso;

import java.util.Scanner;

public class ejercicio37b {
    public static void main(String[] args) {
        System.out.println("Introduce un número entero");
        int num1=new Scanner(System.in).nextInt();
        System.out.println("Introduce otro número entero");
        int num2=new Scanner(System.in).nextInt();
        System.out.println("Introduce otro número entero");
        int num3=new Scanner(System.in).nextInt();

        if(num1>num2){
            if (num1>num3){
                System.out.println("El número mayor es el: " + num1);
            }else {
                System.out.println("El número mayor es es: " + num3);
            }
        } else if (num2>num3) {
            System.out.println("El número mayor es: " + num2);
        }else {
            System.out.println("El número mayor es: " + num3);
        }
    }
}
