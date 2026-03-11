package ejercicios;

import java.util.*;
public class Ejercicio10 {
    public static void main(String[] args){
        System.out.println("Escribe el dia de la semana");
        String semana=new Scanner(System.in).nextLine();
        System.out.println("Escribe el dia de la semana");
        String dia_semana=new Scanner(System.in).nextLine();
        System.out.println("Escribe el mes");
        String mes=new Scanner(System.in).nextLine();
        System.out.println("Escribe el curso");
        String curso=new Scanner(System.in).nextLine();
        System.out.println("Escribe el modulo");
        String modulo=new Scanner(System.in).nextLine();
        System.out.println("Escribe el centro");
        String centro=new Scanner(System.in).nextLine();
        System.out.println("Escribe el ciudad");
        String ciudad=new Scanner(System.in).nextLine();
        System.out.println("Escribe el hora");
        String hora=new Scanner(System.in).nextLine();

        System.out.println("El " + (semana) + " dia " + (dia_semana) + " de " + (mes) +   " tendrá lugar la reunión de evaluación del " + (curso) +  " curso de " + (modulo) +
                "en el " + (centro) + " "+ (ciudad)  +  " Los profesores calificarán al alumnado y se prevé que a las" + (hora) + "horas las notas estén publicadas" +
                "en el tablón de anuncios del centro.");

    }
}
