package ejercicios;

import java.util.*;

public class Ejercicio19 {
    public static  void main(String[] args){
        final double Sueldo= 200; // Sueldo del profesor
        final double COMPLEMENTO_ALUMNO = 15;
        final double dineroMes= 100; //Lo que paga cada alumno al mes

        System.out.println("¿Cuántos alunos hay en la academia? " );
        int numAlumnos = new Scanner(System.in).nextInt();
        //A) Cálculo de lo que cobra el estudiante
        double sueldoProfesor= (Sueldo)+(COMPLEMENTO_ALUMNO*numAlumnos);
        System.out.println("El estudiante que da la clase gana" + sueldoProfesor+" euros");
        //B) Cálculo de lo que gana la academia
        double gananciasAcademia = dineroMes*numAlumnos-sueldoProfesor;
        System.out.println("El estudiante que da la clase gana" + gananciasAcademia);
    }
}
