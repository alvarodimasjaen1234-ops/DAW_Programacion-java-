import java.util.Scanner;
public class Ejercicio14 {
    public static void main(String[] args){
        System.out.println("Dime una frase");
        String frase = new Scanner(System.in).nextLine();

        int longitud = frase.length();
        int postCentral= longitud/2;
        char letra =  frase.charAt(postCentral);
        System.out.println("La posicion central es: " + letra);


    }
}
