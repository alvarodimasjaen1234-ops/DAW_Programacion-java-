package Repasosimulacro;

import bpc.daw.consola.CapaCanvas;
import bpc.daw.consola.Consola;

import java.awt.*;

public class ejercicio5_c {
    public static void main(String[] args) {
        //Creo la consola
        Consola consola=new Consola();

        //Creo la capa canvas y grafics
        CapaCanvas capaCanvas=consola.getCapaCanvas();
        Graphics graphics= capaCanvas.getGraphics();

        //dibujo con grafics
        graphics.setColor(Color.CYAN);
        graphics.fillRect(0,0,640,480);
        graphics.setColor(Color.green);
        graphics.fillRect(0,400,640,80);
        graphics.setColor(Color.YELLOW);
        graphics.fillOval(120,90,100,100);

        try {
            //salgo del programa
            Thread.sleep(10000);
        } catch (InterruptedException e) {
            System.out.println(e.getMessage());
        }

    }
}
