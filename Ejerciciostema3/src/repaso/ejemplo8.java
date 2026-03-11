package repaso;

import bpc.daw.mario.Cañon;
import bpc.daw.mario.Mario;

import java.util.Scanner;

public class ejemplo8 {
    public static void main(String[] args) {
        //Cañon dispara a un mario un máximo de 5 veces
        //Cada vez que dispara, pregunta si quiere disparar de nuevo
        //si dice que sí,dispara de nuevo
        //si dice que no ,el cañon deja de disparar
        Cañon cañon=new Cañon(100,200);
        Mario mario=new Mario(700,200);
        String respuesta="";
       for (int i=0; i<5 && !respuesta.equals("si"); i++){
            cañon.disparar(mario.getX(), mario.getY());
            System.out.println("Quieres parar de disparar");
            respuesta=new Scanner(System.in).nextLine();

        }
        System.out.println("Programa finalizado, cierra objetos");
    }
}
