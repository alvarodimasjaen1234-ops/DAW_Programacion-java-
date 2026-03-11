package repaso;

import java.util.Scanner;

public class ejercicio19 {
    public static void main(String[] args) {
        //constantes
        final int sueldoMensual= 200;
        final int cadaAlumno=15;
        final int precioClases=100;

        //variabes
        int alumnos=0;
        int horasClases=1;

        System.out.println("Introduce la cantidad de alumnos a los que se les da clases");
        alumnos=new Scanner(System.in).nextInt();

        //tengo que calcular cuanto dinero gana el estudiante que da las clases
        int sueldoEstudiante=sueldoMensual+cadaAlumno*(alumnos*horasClases)*4+100;
        System.out.println("El estudiante ganará: " + sueldoEstudiante + " € ");

    }
}
