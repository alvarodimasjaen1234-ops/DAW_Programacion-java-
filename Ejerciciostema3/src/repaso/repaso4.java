package repaso;

import java.util.Scanner;

public class repaso4 {
    public static void main(String[] args) {
        //programa que pide números al usuario hasta que introduzca un 0
        boolean repetir=true;
        while(repetir){
            System.out.println("Introduce un número, 0 para salir");
            int num=new Scanner(System.in).nextInt();
            if (num!=0){
                System.out.println("Número introducido: " + num);

            }else {
                repetir=false;
            }
        }
    }
}
