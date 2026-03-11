package ejerciciosrepasotema2y3;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;

public class ejercicio36 {
    public static void main(String[] args) {
        LocalTime hora1=LocalTime.of(10,15);
        LocalTime hora2=LocalTime.of(11,25);

        long duracion=Duration.between(hora1,hora2).toMinutes();

        System.out.println("Los minutos comprendidos entre las 10:15 y las 11:25 son: " + duracion + " minutos");
    }
}
