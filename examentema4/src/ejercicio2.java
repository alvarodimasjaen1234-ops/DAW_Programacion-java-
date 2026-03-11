import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class ejercicio2 {
    public static void main(String[] args) {
        //array(1)
        List<LocalDate> fechas=new ArrayList<>();
        DateTimeFormatter dateTimeFormatter=DateTimeFormatter.ofPattern("yyyy");
        dateTimeFormatter.format()
        fechas.add();


        //array2
        List<LocalDate>fecha=new ArrayList<>();
        DateTimeFormatter dateTimeFormatter=DateTimeFormatter.ofPattern("yyyy","d");
        LocalDate localDate=LocalDate.of("yyyy","d",1);
        localDate.getDayOfMonth();
        fecha.add();

    }
}
