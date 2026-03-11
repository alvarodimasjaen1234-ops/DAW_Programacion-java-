package repaso;

import java.time.DayOfWeek;
import java.time.LocalDate;

public class ejercicio45b {
    public static void main(String[] args) {
        LocalDate localDate=LocalDate.of(2100,2,28);
        DayOfWeek dayOfWeek=localDate.getDayOfWeek();
        String dia= dayOfWeek.name();
        System.out.println(dia);
    }
}
