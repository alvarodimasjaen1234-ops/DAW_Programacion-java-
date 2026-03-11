package ejerciciosrepasotema2y3;

import java.util.Scanner;

public class ejercicio3 {
    public static void main(String[] args) {
        System.out.println("Introduce una frase");
        String frase1=new Scanner(System.in).nextLine();
        System.out.println("Introduce otra frase");
        String frase2=new Scanner(System.in).nextLine();

        if (frase1.equals(frase2)){
            System.out.println("Las frases son iguales");
        }else {
            System.out.println("Las frases no son iguales");
        }
    }
}
