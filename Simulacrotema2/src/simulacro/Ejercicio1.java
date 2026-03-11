package simulacro;

import bpc.daw.consola.*;

import java.awt.Color;

public class Ejercicio1 {
    public static void main(String[] args) {
        //creamos la consola
       Consola c1=new Consola();

       //creamos la capa de texto
        CapaTexto texto= c1.getCapaTexto();
        //creamos el color
        texto.setColorTexto(Color.RED);


        //Imprimimos el mensaje
        texto.situarCursor(13,23);
        texto.println("Bienvenidos al instituto");
        //Esperar diez segundos
        try {
            Thread.sleep(10000);
        } catch (InterruptedException e) {
            System.out.println(e.getMessage());
        }


    }
}
