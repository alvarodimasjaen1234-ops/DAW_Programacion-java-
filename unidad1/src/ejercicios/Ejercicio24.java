package ejercicios;

import java.util.Scanner;

public class Ejercicio24 {
    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);

        System.out.println("La edad de la primera persona es");
        int edad1=new Scanner(System.in).nextInt();

        System.out.println("La edad de la segunda persona es");
        int edad2=new Scanner(System.in).nextInt();

        boolean ambosMayores = (edad1>= 18) != (edad2 >= 18);
        System.out.println("¿Son los dos mayores de edad? " + ambosMayores);

        boolean primeraEsmayor = edad1 > edad2;
        System.out.println("¿La primera persona es mayor que la segunda? " + primeraEsmayor);
    }

}
