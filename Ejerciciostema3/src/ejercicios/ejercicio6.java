package ejercicios;

import java.util.Scanner;

public class ejercicio6 {
    public static void main(String[] args) {
        //Le pregunta al usuario si es mayor de edad
        System.out.println("¿Eres mayor de edad (si/no)? ");
        String opcion= new Scanner(System.in).nextLine();
         while (true){
             //si es mayor de edad se mostrará por pantalla que es mayor
             if (opcion.equals("si")){
                 System.out.println("El usuario es mayor de edad");
                 break;
             }else if (opcion.equals("no")){
                 //si es menor se mostrará por pantalla que es menor
                 System.out.println("El usuario es menor de edad");
                 break;
             }else {
                 //si el usuario no escribe si o no se mostrará el siguiente mensaje
                 System.out.println("No te entiendo inténtalo de nuevo.");
                 break;
             }
         }

    }
}
