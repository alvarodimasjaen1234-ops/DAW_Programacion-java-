package Repasosimulacro;

import bpc.daw.consola.CapaFondo;
import bpc.daw.consola.CapaTexto;
import bpc.daw.consola.Consola;

import java.awt.*;

public class ejercicio1_C {
    public static void main(String[] args) {
        //Creo la consola
        Consola consola=new Consola();

        //Creo una capa texto
        CapaTexto capaTexto= consola.getCapaTexto();

        //Mostrar por pantalla el mensaje
        capaTexto.setColorTexto(Color.RED);
        capaTexto.situarCursor(13,23);
        capaTexto.println("Bienvenidos al instituto");

        try {
            Thread.sleep(10000);
        } catch (InterruptedException e) {
            System.out.println(e.getMessage());
        }
    }
}
