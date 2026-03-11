import java.util.Scanner;

public class Ejercicio1 {
    public static void main(String[] args) {
        System.out.println("Dime tu nombre");
        String nombre=new Scanner(System.in).nextLine();
        System.out.println("Dime tus apellidos");
        String apellidos=new Scanner(System.in).nextLine();
        System.out.println("Dime tu fecha de nacimiento");
        String fecha=new Scanner(System.in).nextLine();
        System.out.println("Ficha personal: " + nombre + ", " + apellidos + ", " + fecha);
    }
}
