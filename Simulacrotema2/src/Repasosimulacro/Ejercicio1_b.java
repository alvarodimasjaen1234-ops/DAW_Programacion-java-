package Repasosimulacro;

import bpc.daw.consola.CapaTexto;
import bpc.daw.consola.Consola;

import java.awt.*;

public class Ejercicio1_b {
    public static void main(String[] args) {
        //Creamos la consola
        Consola consola = new Consola();

        //Creamos la capa texto
        CapaTexto capaTexto = consola.getCapaTexto();

        //Le decimos el color del texto
        capaTexto.setColorTexto(Color.RED);

        //Imprimimos por pantalla
        capaTexto.situarCursor(13, 23);
        capaTexto.println("Hola me llamo Álvaro");

        //Esperamos 10 segundos
        try {
            Thread.sleep(10000);

        } catch (InterruptedException e) {
            System.out.println(e.getMessage());
        }
    }
}