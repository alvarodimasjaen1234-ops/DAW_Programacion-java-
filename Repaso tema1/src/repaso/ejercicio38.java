package repaso;

import java.util.Scanner;

public class ejercicio38 {
    public static void main(String[] args) {
        System.out.println("Dime un número comprendido entre 10 y 56");
        int num=new Scanner(System.in).nextInt();

        if (num>=10 && num <=56){
            System.out.println("Es correcto");
        }else {
            System.out.println("No es correcto");
        }
    }
}
