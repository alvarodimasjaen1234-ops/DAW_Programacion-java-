package ejerciciosrepasotema2y3;

import java.util.Random;

public class ejercicio43b {
    public static void main(String[] args) {
        Random random=new Random();
        int contador=0;
        boolean terminar=false;

        while (contador < 20 && !terminar) {
            int numero= random.nextInt(51);
            System.out.println(numero);
            contador++;

            if (numero != 0 && numero %10 == 0) {
                System.out.println("Programa finalizado");
                terminar=true;
            }
        }
    }
}
