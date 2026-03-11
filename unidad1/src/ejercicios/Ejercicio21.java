package ejercicios;

import java.util.*;

public class Ejercicio21 {
    public static void main (String[] args){
        System.out.println("¿Cuántas preguntas respondió bien de teoría?");
        int teoriaAcertadas=new Scanner(System.in).nextInt();

        System.out.println("¿Cuántas preguntas respondió bien de problemas?");
        int problemasAcertados=new Scanner(System.in).nextInt();

        double notaTeoria = ((double) teoriaAcertadas / 8) * 4;
        double notaProblemas = ((double) problemasAcertados / 4) * 6;
        double notaTotal= notaTeoria + notaProblemas;

        System.out.println("Nota en teoría " + notaTeoria + "   / 4.0" );
        System.out.println("Nota en problemas " + notaProblemas + " / 6.0" );
        System.out.println("Nota final del examen " + notaTotal + " / 10.0" );
    }

}
