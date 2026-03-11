import java.util.Scanner;

public class Ejercicio06 {
    public static void main(String[] args){
        System.out.println("Introduce tu edad");
        int edad=new Scanner(System.in).nextInt();
        System.out.println("Introduce tus años de antiguedad");
        int antiguedad=new Scanner(System.in).nextInt();

        System.out.println("¿Puede conducir?: " + "\n" +  (edad>=21) + "\n" + (antiguedad >=2));
        System.out.println("La compañía te puede aplicar un recargo por conductor joven: "  +  "\n" + (edad<25));

    }
}
