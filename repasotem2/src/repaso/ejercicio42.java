package repaso;

import java.util.Random;

public class ejercicio42 {
    public static void main(String[] args) {
        Random r = new Random();
        System.out.println("Número aleatorio entre 29 y 65 con la clase Random: " + r.nextInt(29,65));
        System.out.println("Número aleatorio entre 29 y 65 con la clase Math: " + (int) (Math.random()*(65-29))+29);//con round entra el 65 también
    }
}
