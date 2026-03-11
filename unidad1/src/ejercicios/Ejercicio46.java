package ejercicios;

import java.util.*;

public class Ejercicio46 {
    public static void main(String[] args){
      char caracter ='A';

      int valorAscii = (int) caracter;

      //verificamos si lo es
        if ((valorAscii>=65 && valorAscii <=90) || (valorAscii>= 97 && valorAscii <= 122))
        {
            System.out.println("Es una letra");
        } else {
            System.out.println("No es una letra");
        }
    }
}
