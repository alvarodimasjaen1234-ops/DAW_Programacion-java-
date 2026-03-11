package repaso;

import java.util.Scanner;

public class ejercicio37 {
    public static void main(String[] args) {
        System.out.println("Introduce un número");
        int numero=new Scanner(System.in).nextInt();

        String binario=Integer.toBinaryString(numero);
        String hexa=Integer.toHexString(numero);
        System.out.println("El número en binario es: " + binario + "." + "El número en hexa es: " + hexa);
    }
}
