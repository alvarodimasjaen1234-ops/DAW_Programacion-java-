package repaso;

import java.util.Scanner;

public class repaso6 {
    public static void main(String[] args) {
        boolean repetir=true;
        while (repetir){
            System.out.println("""
                    Elige una de las siguientes opciones
                    1. Comprar coche
                    2.Mostrar lista de coches vendidos
                    3. Salir
                    """);
            int opcion= new Scanner(System.in).nextInt();
            switch (opcion){
                case 1-> System.out.println("Has comrpado un coche");
                case 2 -> System.out.println("La lista de coches vendidos es: ........");
                case 3 -> {
                    System.out.println("Has elegido salir");
                    repetir=false;
                }
                default -> System.out.println("Opción incorrecta");
            }

        }
    }
}
