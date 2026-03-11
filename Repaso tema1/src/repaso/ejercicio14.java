package repaso;

import java.util.Scanner;

public class ejercicio14 {
    public static void main(String[] args) {
        System.out.println("Introduce el número de euros");
        double cantidad=new Scanner(System.in).nextDouble();

        double dolares= cantidad *1.42;
        double libras= cantidad *87.13 / 100;
        double yens= cantidad *113.86;
        double pesetas= cantidad *166.386;

        System.out.println(cantidad + " euros son: " +
                "\n" + dolares + " $" +
                "\n" + libras + " ₤" +
                "\n" + yens + " \u00A5" +
                "\n" + pesetas + " \u20A7");
    }
}
