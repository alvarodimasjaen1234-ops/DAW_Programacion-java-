package Ejercicios;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ejercicio3b {
    public static void main(String[] args) {
        System.out.println("Introduce un número entre 1 y 12");
        String num=new Scanner(System.in).nextLine();
        if (num.matches("\\d")) {
            int mes=Integer.parseInt(num);
            if (mes < 1 || mes > 12) {
                System.out.println("Debe introducir un número entre 1 y 12");
            }else {
                int year= LocalDate.now().getYear();

                LocalDate fecha=LocalDate.of(year,mes,1);
                int numDias=fecha.lengthOfMonth();
                List<LocalDate> fechas=new ArrayList<>();
                for (int i =1; i <=numDias ; i++) {
                    fechas.add(LocalDate.of(year,mes,i));
                }
                for (int i =0; i <fechas.size() ; i++) {
                    System.out.println(fechas.get(i));
                }
                System.out.println("Tamaño de la lista con todas las fechas: " + fechas.size());
            }
        }else {
            System.out.println("No has introducido un número entero positivo");
        }
    }
}
