package tema3;

import java.util.Scanner;

public class ejercicio6 {
    public static void main(String[] args) {
        String respuesta = null;
        boolean repetir = true;
        while(repetir){
            System.out.println("Eres mayor de edad (sí/no)?");
            respuesta = new Scanner(System.in).nextLine();
            if(!respuesta.equals("sí") && !respuesta.equals("no")){
                System.out.println("Lo siento, no te he entendido");
            }else{
                repetir = false;
            }
        }
        if(respuesta.equals("sí")){
            System.out.println("El usuario es mayor de edad");
        }else{
            System.out.println("El usuario es menor de edad");
        }
    }
}
