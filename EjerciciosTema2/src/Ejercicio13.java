import java.util.Scanner;
public class Ejercicio13 {
    public static void main(String[] args){
        System.out.println("Dime tu nombre");
        String nombre = new Scanner(System.in).nextLine();
        System.out.println("Tu nombre en mayúscula es " + nombre.toUpperCase());
        System.out.println("Tu nombre en minúsculas es " + nombre.toLowerCase());
        System.out.println("El total de caracteres es " + nombre.length());
    }
}
