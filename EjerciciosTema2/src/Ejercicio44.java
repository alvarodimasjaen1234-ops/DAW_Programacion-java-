import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Ejercicio44 {
    public static void main(String[] args) {
      LocalDate localDate= LocalDate.now();
      System.out.println("La fecha actual es: " + localDate);

      DateTimeFormatter formatter= DateTimeFormatter.ofPattern("dd/MM/yyyy");
      String format= localDate.format(formatter);

      System.out.println("La fecha actual es : " + format);
    }
}
