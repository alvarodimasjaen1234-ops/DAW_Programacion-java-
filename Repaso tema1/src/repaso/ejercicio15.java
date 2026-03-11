package repaso;

import java.awt.desktop.ScreenSleepEvent;
import java.util.Scanner;

public class ejercicio15 {
    public static void main(String[] args) {
        System.out.println("Introduce la temperatura en grados Centígrados");
        int gradosCentigrados=new Scanner(System.in).nextInt();

        double farenheit=(gradosCentigrados * 9.0)/5 + 32;

        System.out.println("La temperatura en grados Farenheit es: " + farenheit);
    }
}
