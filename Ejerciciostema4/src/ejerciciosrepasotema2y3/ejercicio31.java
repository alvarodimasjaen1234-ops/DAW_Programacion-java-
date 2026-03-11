package ejerciciosrepasotema2y3;

import java.time.LocalDate;

public class ejercicio31 {
    public static void main(String[] args) {
        LocalDate fecha=LocalDate.now();

        System.out.println("Día: " + fecha.getDayOfMonth());
        System.out.println("Mes: " + fecha.getMonthValue());
        System.out.println("Año " + fecha.getYear());

    }
}
