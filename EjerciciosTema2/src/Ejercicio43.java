import java.text.NumberFormat;

public class Ejercicio43 {
    public static void main(String[] args) {
    //Creo el número entero
       double pi=4*Math.atan(1);
       NumberFormat numberFormat=NumberFormat.getNumberInstance();
       numberFormat.setMaximumFractionDigits(4);
        System.out.println(numberFormat.format((pi)));



    }
}
