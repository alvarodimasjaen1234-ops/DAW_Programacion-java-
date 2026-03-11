package repaso;

import java.util.Scanner;

public class ejercicio26 {
    public static void main(String[] args) {
        System.out.println("¿Cuántos segundos quieres esperar?");
        int segundos=new Scanner(System.in).nextInt();
        try {
            Thread.sleep(segundos);
        } catch (InterruptedException e) {
            System.out.println(e.getMessage());
        }
        System.out.println("Programa finalizado");
    }
}
