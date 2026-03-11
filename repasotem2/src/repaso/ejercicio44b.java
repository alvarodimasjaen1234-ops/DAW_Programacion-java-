package repaso;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class ejercicio44b {
    public static void main(String[] args) {
        LocalDate localDate=LocalDate.now();
        DateTimeFormatter formato1=DateTimeFormatter.ofPattern("dd/MM/yy");
        DateTimeFormatter formato2=DateTimeFormatter.ofPattern("dd-MM-yy");
        String dia1=localDate.format(formato1);
        String dia2=localDate.format(formato2);
        System.out.println(dia1 + "\n" + dia2);

    }
}
