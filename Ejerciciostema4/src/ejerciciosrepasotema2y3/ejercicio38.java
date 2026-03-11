package ejerciciosrepasotema2y3;

import java.time.LocalDate;
import java.time.LocalTime;

public class ejercicio38 {
    public static void main(String[] args) {
      String[] diasSemana={
              "Lunes", "Martes", "Miércoles", "Jueves", "Viernes",
              "Sábado", "Domingo"
      };

        LocalDate hoy=LocalDate.now();

        int numeroDia= hoy.getDayOfWeek().getValue();

        String nombreDia=diasSemana[numeroDia - 1];

        System.out.println("Hoy es " + nombreDia);
    }
}
