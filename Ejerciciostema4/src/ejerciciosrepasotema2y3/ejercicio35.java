package ejerciciosrepasotema2y3;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class ejercicio35 {
    public static void main(String[] args) {
        System.out.println("Introduce una fecha");
        String textoFecha=new Scanner(System.in).nextLine();

        try {
            DateTimeFormatter formato=DateTimeFormatter.ofPattern("dd/MM/yyyy");
            LocalDate fechaIntroducida=LocalDate.parse(textoFecha,formato);

            LocalDate fechaComparacion=LocalDate.of(fechaIntroducida.getYear(),10,16);

            if (fechaIntroducida.isBefore(fechaComparacion)) {
                System.out.println("La fecha va antes del 16 de octubre de ese año");
            }else {
                System.out.println("La fecha no va antes del 16 de octubre de ese año");
            }
        } catch (Exception e) {
            System.out.println("La fecha introducida no es válida");
        }

    }
}
