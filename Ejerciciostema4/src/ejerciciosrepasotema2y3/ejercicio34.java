package ejerciciosrepasotema2y3;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class ejercicio34 {
    public static void main(String[] args) {
        LocalDate fecha=LocalDate.now();

        DateTimeFormatter formato=DateTimeFormatter.ofPattern("dd-MM-yyyy");

        System.out.println(fecha.format(formato));
    }
}
