package repaso;

import java.text.NumberFormat;

public class ejercicio43b {
    public static void main(String[] args) {
        NumberFormat numberFormat=NumberFormat.getInstance();
        double pi=4*Math.atan(1);
        numberFormat.setMaximumFractionDigits(4);
        String resultado=numberFormat.format(pi);
        System.out.println("La solcuión es: " + resultado);
    }
}
