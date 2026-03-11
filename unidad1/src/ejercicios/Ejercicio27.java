package ejercicios;

import java.util.Scanner;

public class Ejercicio27 {
    public static void main(String[] args){
     System.out.println("Dime tu edad");
     int edad=new Scanner(System.in).nextInt();
     boolean menoresDEEDAD= edad<18;
     boolean mayoresDEEDAD= edad>=18;
     System.out.println(menoresDEEDAD||mayoresDEEDAD);

     boolean descuento= menoresDEEDAD;
     System.out.println("Descuento " + descuento);
    }
}
