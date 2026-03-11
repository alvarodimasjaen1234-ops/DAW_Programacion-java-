package repaso;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class ejercicio44 {
    public static void main(String[] args) {
        LocalDate localDate=LocalDate.now();
        DateTimeFormatter dateTimeFormatter=DateTimeFormatter.ofPattern("dd/MM/yy");
        DateTimeFormatter dateTimeFormatter1=DateTimeFormatter.ofPattern("dd-MM-yy");
        //el format devuelve un string en el que la fecha aparece con el formato indicado en el datetimeformatter
        String fecha1=localDate.format(dateTimeFormatter);
        String fecha2=localDate.format(dateTimeFormatter1);
        System.out.println(fecha1 + "\n" + fecha2);
    }
}
