package ejerciciosrepasotema2y3;

import java.util.Scanner;

public class ejercicio49 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Escribe un número");
        String texto=sc.nextLine();

        try {
            int numero=Integer.parseInt(texto);

            System.out.println("Las primeras 10 potencias de " + numero + " son:");

            for (int i = 0; i <=10 ; i++) {
                long potencia=(long) Math.pow(numero,i);
                System.out.println(numero + "^" + i + "= " + potencia);
            }
        }catch (NumberFormatException e){
            System.out.println(texto + " no es un número válido");
        }
        sc.close();
    }
}
