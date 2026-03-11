package ejercicios;

import java.util.Scanner;

public class ejercicio6d {
    public static void main(String[] args) {
        String respuesta=null;
        boolean repetir=true;
        while (repetir){
            System.out.println("¿Eres mayor de edad (si/no)?");
            respuesta=new Scanner(System.in).nextLine();
            if (!respuesta.equals("si") && !respuesta.equals("no")){
                System.out.println("No te entiendo, vuelva a introducir la respuesta");
            }else {
                repetir=false;
            }
        }
        if (respuesta.equals("si")){
            System.out.println("El usuario es mayor de edad");
        }else {
            System.out.println("El usuario es menor de edad");
        }
    }
}
