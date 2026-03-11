package ejercicios;

import java.util.Scanner;

public class Ejercicio26 {
    public static void main(String[] args){
        System.out.println("Introduce tu nota");
        int nota=new Scanner(System.in).nextInt();

        boolean aprobado= nota>=5;
        boolean suspenso= nota<5;

        System.out.println("¿Has aprobado?" + aprobado);
        System.out.println("¿Has suspendido?" + suspenso);

    }
}
