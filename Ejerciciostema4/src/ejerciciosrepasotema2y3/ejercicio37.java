package ejerciciosrepasotema2y3;

import javax.swing.text.html.CSS;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class ejercicio37 {
    public static void main(String[] args) {
        System.out.println("Introduce una en el formato hora:minutos");
        String textoHora=new Scanner(System.in).nextLine();

        try {
            DateTimeFormatter formato=DateTimeFormatter.ofPattern("H:mm");
            LocalTime hora=LocalTime.parse(textoHora,formato);

            int minutos= hora.getHour() * 60 + hora.getMinute();

            System.out.println("Han pasado " + minutos + " minutos desde las 00:00");

        } catch (Exception e) {
            System.out.println("La hora introducida no es válida");
        }
    }
}
