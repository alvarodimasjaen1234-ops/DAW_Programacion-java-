package ejercicios;

import java.util.Random;

public class ejercicio5 {
    public static void main(String[] args) {
          Random random=new Random();
          boolean repetir=true;
          int numero=0;

          while (repetir){
              numero=random.nextInt(0,11);
              if (numero!=10){
                  System.out.println(numero);
              }else {
                  repetir=false;
              }
          }
    }
}
