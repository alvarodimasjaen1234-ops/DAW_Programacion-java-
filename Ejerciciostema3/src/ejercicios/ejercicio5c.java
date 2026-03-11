package ejercicios;

import java.util.Random;

public class ejercicio5c {
    public static void main(String[] args) {
        //creo el número random
        Random random=new Random();
        boolean repetir=true;
        int numero=0;

        //bucle
        while (repetir){
            numero= random.nextInt(0,11);
            if (numero!=10){
                System.out.println(numero);
            }else {
                repetir=false;
            }
        }
    }
}
