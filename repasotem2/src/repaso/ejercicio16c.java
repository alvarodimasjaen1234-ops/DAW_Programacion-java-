package repaso;

import java.util.Scanner;

public class ejercicio16c {
    public static void main(String[] args) {
        String texto1;
        String texto2;
        boolean comprobacion;
        System.out.println("Introduce el texto 1");
        texto1=new Scanner(System.in).nextLine();
        System.out.println("Introduce el texto 2");
        texto2=new Scanner(System.in).nextLine();
        comprobacion=texto1.contains(texto2);
        System.out.println("¿El texto 2 está incluido en el texto 2?: " + comprobacion);
    }
}
