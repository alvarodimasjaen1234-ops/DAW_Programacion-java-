package InstanceOf;

import java.util.Scanner;

public class Programa {
    public static void main(String[] args) {
        Tienda tienda=new Tienda();
        String opcion="";
        do {
            System.out.println("""
                    Eija uan de las siguientes opciones:
                        1.Mostrar todos los animales de la tienda
                        2.Comprar un animal
                        3. Escuchar a todos los canarios
                        4. Salir
                    """);
            opcion=new Scanner(System.in).nextLine();
            switch (opcion){
                case "1"->{
                    for (int i = 0; i < tienda.totalAnimales(); i++) {
                        System.out.println("Animal"+ tienda.getAnimal(i).getNombre() + " ; Precio: " + tienda.getAnimal(i).getPrecio());
                    }
                }
                case "2"->{
                    System.out.println("Dime la posición del animal");
                    int pos =new Scanner(System.in).nextInt();
                    tienda.vender(tienda.getAnimal(pos));
                }
                case "3"->{
                    for (int i = 0; i < tienda.totalAnimales(); i++) {
                        if (tienda.getAnimal(i) instanceof  Canario canario){
                            canario.cantar();
                        }
                    }
                }
                case "4"-> {
                    System.out.println("Ha elegido salir.");
                }
                default ->{
                    System.out.println("Opción incorrecta");
                }
            }
        }while (!opcion.equals("4"));
    }
}
