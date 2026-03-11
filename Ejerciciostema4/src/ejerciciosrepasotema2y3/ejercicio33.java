package ejerciciosrepasotema2y3;

import java.time.LocalDate;
import java.util.Scanner;

public class ejercicio33 {
    public static void main(String[] args) {
        System.out.println("Introduce un año");
        int ano=new Scanner(System.in).nextInt();

        LocalDate fecha=LocalDate.of(ano,1,1);
        boolean esBisiesto=fecha.isLeapYear();

        if (esBisiesto) {
            System.out.println("El año " + ano + " es bisiesto.");
        }else {
            System.out.println("El año " + ano + " no es bisiesto ");
        }
    }
}
