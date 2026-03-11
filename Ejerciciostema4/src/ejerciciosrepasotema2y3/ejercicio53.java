package ejerciciosrepasotema2y3;

import java.util.Random;

public class ejercicio53 {
    public static void main(String[] args) {
        Random random=new Random();

        //contraseña entre 1000 y 10000
        int contraseña= random.nextInt(9001) + 1000;

        int intento;
        int contador= 0;

        do {
            intento =random.nextInt(9001)+ 1000;
            contador++;
        }while (intento!=contraseña);

        System.out.println("Contraseña: " + contraseña);
        System.out.println("Adivina tras " + contador + " intentos");

    }
}
