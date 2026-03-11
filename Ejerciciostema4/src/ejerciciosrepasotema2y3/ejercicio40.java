package ejerciciosrepasotema2y3;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class ejercicio40 {
    public static void main(String[] args) {
        LocalDate hoy=LocalDate.now();

        DateTimeFormatter formato= DateTimeFormatter.ofPattern("eeee");

        String nombre=hoy.format(formato);

        System.out.println("Hoy es " + nombre);
    }
}
