package ejercicios;
import bpc.daw.objetos.DepositoAgua;

import java.util.Random;

public class ejercicio7 {
    public static void main(String[] args) {
        Random random = new Random();
        // Genera un número entre 0 y 100
        int numero = random.nextInt(101);
        //Creo el depósito de agua
        DepositoAgua depositoAgua= new DepositoAgua(numero,100);
        boolean añadirLitro= depositoAgua.añadirLitro();
        while (añadirLitro){
            System.out.println("La capacidad inicial fué: " +numero);
            //volver a generar un número
            numero = random.nextInt(101);
            System.out.println("Los litros añadidos fueron: " + numero);

            añadirLitro=false;
        }
    }
}
