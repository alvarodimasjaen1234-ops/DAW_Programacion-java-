package ejerciciosrepasotema2y3;

import java.time.LocalDate;

public class ejercicio39 {
    public static void main(String[] args) {
        LocalDate hoy=LocalDate.now();

        String nombre=hoy.getDayOfWeek().name();

        System.out.println("Hoy es " + nombre);
    }
}
