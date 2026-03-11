import java.time.DayOfWeek;
import java.time.LocalDate;

public class Ejercicio45 {
    public static void main(String[] args) {
        //Creo el localdate con los datos correspondientes
        LocalDate localDate=LocalDate.of(2100,2,28);
        //Pido .getdayofweek para que me devuelva el nombre del día de la semana
        DayOfWeek dayOfWeek=localDate.getDayOfWeek();
        //Imprimo por pantalla
        System.out.println("El día de la semana del 28 de febrero de 2100 será: " + dayOfWeek );
    }
}
