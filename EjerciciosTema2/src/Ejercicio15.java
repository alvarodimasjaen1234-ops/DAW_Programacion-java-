import java.util.Scanner;

public class Ejercicio15 {
    public static void main(String[] args) {
        String cad="Hola";
        System.out.println("Introduce la contraseña: ");

        String clave=new Scanner(System.in).nextLine();
        boolean comparacion=clave.equals(cad);
       if (comparacion==true){
           System.out.println("La contraseña es correcta");
       }else {
           System.out.println("La contraseña es incorrecta");

       }


    }
}
