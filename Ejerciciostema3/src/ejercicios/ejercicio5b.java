package ejercicios;

import java.util.Random;

public class ejercicio5b {
    public static void main(String[] args) {
        Random random=new Random();

        int numero= random.nextInt(11);

        while (numero!=10){
            System.out.println("Número generado : " + numero);
            //vuelvo a generar un número
            numero= random.nextInt(11);
        }
        System.out.println("Número generado: " + numero);
        System.out.println("Programa terminado");
    }
}
