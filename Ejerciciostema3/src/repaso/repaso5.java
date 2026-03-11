package repaso;

import java.util.Scanner;

public class repaso5 {
    public static void main(String[] args) {
        //programa que pide números al usuario hasta que introduzca un 0
        //muestra los número introducidos sin contar el 0
        int contador=0;
        boolean repetir=true;
        while (repetir){
            System.out.println("Introduce un número, 0 para salir");
            int num=new Scanner(System.in).nextInt();
            if (num!=0){
                System.out.println("El número introducido es: " + num);
                contador++; //contador=contador+1

            }else {
                repetir=false;
            }
        }
        System.out.println("El número de números introducidos ha sido: " + contador);
    }
}
