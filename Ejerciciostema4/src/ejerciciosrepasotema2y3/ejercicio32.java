package ejerciciosrepasotema2y3;

import java.time.LocalTime;

public class ejercicio32 {
    public static void main(String[] args) {
        LocalTime hora=LocalTime.now();

        System.out.println("Hora:  " + hora.getHour());
        System.out.println("Minutos: " + hora.getMinute());
        System.out.println("Segundos: " + hora.getSecond());
    }
}
