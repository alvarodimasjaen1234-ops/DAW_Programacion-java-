package ejercicios;

import java.util.Scanner;

public class ejercicio6b {
    public static void main(String[] args) {
        System.out.println("¿Eres mayor de edad (si/no)?");
        String opcion=new Scanner(System.in).nextLine();

        while (true){
            if (opcion.equals("si")){
                System.out.println("Eres mayor de edad");
                break;
            }else if (opcion.equals("no")){
                System.out.println("El usuario es menor de edad");
                break;
            }else {
                System.out.println("No te entiendo, inténtalo de nuevo");
                break;
            }
        }
    }
}
