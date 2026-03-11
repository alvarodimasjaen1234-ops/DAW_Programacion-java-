import java.util.Scanner;

public class Ejercicio18 {
    public static void main(String[] args){
        //preguntamos al usuario
        System.out.println("Cuál es tu correo?:");
        String correo=new Scanner(System.in).nextLine();
        //extraemos el nombre y dominio
        int pos=correo.indexOf("@");
        String extraerNombre=correo.substring(0,pos);
        String extraerDominio= correo.substring(pos+1);
        //imprimimos por pantalla
        System.out.println("El nombre es: " + extraerNombre);
        System.out.println("El dominio es: " + extraerDominio);

    }
}
