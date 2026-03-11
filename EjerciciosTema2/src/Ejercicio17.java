import java.util.Scanner;

public class Ejercicio17 {
    public static void main(String[] args){
        System.out.println("Dime tu nombre:");
        String nombre =new Scanner(System.in).nextLine();
        System.out.println("Dime tu dominio");
        String dominio=new Scanner(System.in).nextLine();
     if (dominio.endsWith(".com")|| dominio.endsWith(".es")){
         String email=nombre +"@" + dominio;
         System.out.println("La direccion es: " + email);

     }else{
         System.out.println("El dominio es incorrecto");
     }
    }
}
