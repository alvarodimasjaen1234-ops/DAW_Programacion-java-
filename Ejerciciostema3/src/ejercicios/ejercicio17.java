package ejercicios;

import javax.sound.midi.Soundbank;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.Scanner;

public class ejercicio17 {
    public static void main(String[] args) {
        System.out.println("Dime un número de mes entre (1 y 12)");
        int mes=new  Scanner(System.in).nextInt();
        System.out.println("Dime un número del año");
        int year=new Scanner(System.in).nextInt();
        int dia=1;

        LocalDate localDate=LocalDate.of(year,mes,dia);
        int numDias=localDate.lengthOfMonth();
        if (mes>=1 && mes <=12){
            while (dia<=numDias){
                System.out.println(dia + "/" + mes + "/" + year);
                dia++;

            }

        }else{
            System.out.println("Mes no valido");
        }






    }
}

