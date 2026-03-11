package Ejercicios;

import java.util.Scanner;

public class ejercicio27 {
    public static void main(String[] args) {
        String[][] horario={
                {"Lunes", "8:15-10:15","Base de datos"},
                {"Lunes", "10:15-11:15","Fol"},
                {"Lunes","11:45-12:45","Entornos de desarrollo"},
                {"Martes","8:15-10:15","Programación"},
                {"Martes", "10:15-11:15", "Base de datos"},
                {"Martes", "11:45-12:45", "Base de datos"},
                {"Martes", "12:45-14:45","Sistemas informáticos"},
                {"Miércoles", "8:15-10:15", "Programación"},
                {"Miércoles", "10:15-11:15", "Lenguaje de marcas"},
                {"Miércoles", "11:45-12:45", "Lenguaje de marcas"},
                {"Miércoles", "12:45-14:45", "Base de datos"},
                {"Jueves", "8:15-10:15","Programación"},
                {"Jueves", "10:15-11:15", "Lenguaje de marcas"},
                {"Jueves", "11:45-12:45", "Sostenibilidad"},
                {"Jueves", "12:45-13:45", "Fol"},
                {"Jueves", "13:45-14:45", "Digitalización" },
                {"Viernes", "8:15-11:15", "Sistemas informáticos"},
                {"Viernes", "11:45-12:45", "Fol"},
                {"Viernes", " 12:45-14:45", "Programación"}
        };

        System.out.println("Introduce el nombre de la asignatura");
        String nombreAsignatura=new Scanner(System.in).nextLine();

        boolean encontrada=false;

        for (int i = 0; i < horario.length; i++) {
            if (horario[i][2].equalsIgnoreCase(nombreAsignatura)){
                System.out.println(horario[i][0] + " de " + horario [i][1]);
                encontrada=true;
            }
        }
        if (!encontrada) {
            System.out.println("No hay clases de esa asignatura");
        }
    }
}
