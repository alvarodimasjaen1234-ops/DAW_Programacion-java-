package Repasosimulacro;

import bpc.daw.consola.CapaTexto;
import bpc.daw.consola.Consola;

import java.awt.*;

public class ejercicio1_d {
    public static void main(String[] args) {
        //Creo la consola
        Consola consola=new Consola();

        //Creo la capa texto
        CapaTexto capaTexto= consola.getCapaTexto();
        capaTexto.setColorTexto(Color.RED);
        capaTexto.situarCursor(12,23);
        capaTexto.println("Bienvenidos al instituto");


        //Finalizar programa
        try {
            Thread.sleep(10000);
        } catch (InterruptedException e) {
            System.out.println(e.getMessage());
        }
    }
}
