package Repasosimulacro;

import bpc.daw.consola.CapaCanvas;
import bpc.daw.consola.CapaFondo;
import bpc.daw.consola.Consola;
import bpc.daw.consola.Teclado;

import java.awt.*;


public class ejercicio5_b {
    public static void main(String[] args) {
        //Creo la consola
        Consola consola=new Consola();

        //Dibujo con canvas
        CapaCanvas capaCanvas=consola.getCapaCanvas();
        //Con grafic dibujo
        Graphics graphics= capaCanvas.getGraphics();
        graphics.setColor(Color.CYAN);
        graphics.fillRect(0,0,640,400);
        graphics.setColor(Color.GREEN);
        graphics.fillRect(0,400,640,80);
        graphics.setColor(Color.yellow);
        graphics.fillOval(120,90,50,50);


        //Creo el teclado para salir del programa
        Teclado teclado= consola.getTeclado();
        teclado.setTipoCursor(Teclado.CURSOR_NULO);
        teclado.leerCaracter();
    }
}
