package ejercicios;

import java.util.Scanner;

public class Ejercicio15 {
    public static void main(String[] args){
        System.out.println("Introduce los grados en celsius para convertirlos en Fareheint ");
        double gradosCentigrados=new Scanner(System.in).nextDouble();
        double gradosFareheint= ((9.0/5) * gradosCentigrados) * 32;
        System.out.println(gradosCentigrados + " Grados centígrados son " + gradosFareheint + " grados Fareheint");
    }
}
