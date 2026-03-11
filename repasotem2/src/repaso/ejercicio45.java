package repaso;

import java.time.DayOfWeek;
import java.time.LocalDate;

public class ejercicio45 {
    public static void main(String[] args) {
        LocalDate localDate=LocalDate.of(2100,2,28);
        DayOfWeek dia=localDate.getDayOfWeek();
        String nombreDia= dia.name();
        System.out.println(nombreDia);
    }
}
