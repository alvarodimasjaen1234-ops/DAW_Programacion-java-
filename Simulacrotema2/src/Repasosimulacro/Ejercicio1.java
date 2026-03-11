package Repasosimulacro;

import bpc.daw.consola.CapaTexto;
import bpc.daw.consola.Consola;

import java.awt.*;

public class Ejercicio1 {
    public static void main(String[] args) {
        //Creo la consola
        Consola consola= new Consola();

        //Creamos la capa texto
        CapaTexto capaTexto= consola.getCapaTexto();

        //Le indicamos el color
        capaTexto.setColorTexto(Color.RED);

        //Imprimimos el mensaje por pantalla
        capaTexto.situarCursor(13,23);
        capaTexto.println("Bienvenidos al instituto");
        //Esperamos 10 segundos
        try {
            Thread.sleep(10000);
        } catch (InterruptedException e) {
            System.out.println(e.getMessage());
        }
    }
}
