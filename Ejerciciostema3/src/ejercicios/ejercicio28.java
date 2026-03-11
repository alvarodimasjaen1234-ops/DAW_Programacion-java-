package ejercicios;

import java.util.Scanner;

public class ejercicio28 {
    public static void main(String[] args) {
        final int NUMEROEXAMEN=10;

        boolean repetir=true;
        int media=0;
        int i=0;

        for (i = 0; repetir && i <NUMEROEXAMEN ; i++) {
            System.out.println("Introduce una nueva nota");
            int notas=new Scanner(System.in).nextInt();

            if (notas<5){
                System.out.println("Has suspendiddo");
                repetir=false;
            }else {
                media+=notas;
            }
        }
        if (i==NUMEROEXAMEN){
            media=media/NUMEROEXAMEN;
            System.out.println("La nota media del alumno es " + media);
        }
    }
}
