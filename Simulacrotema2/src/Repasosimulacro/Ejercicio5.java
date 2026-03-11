package Repasosimulacro;

import bpc.daw.consola.CapaCanvas;
import bpc.daw.consola.Consola;
import bpc.daw.consola.Teclado;

import java.awt.*;

public class Ejercicio5 {
    public static void main(String[] args) {
        //Creo la consola
        Consola consola=new Consola();

        //Dibujo con capa canvas
        CapaCanvas canvas=consola.getCapaCanvas();
        Graphics graphics= canvas.getGraphics();
        //añado rectángulo verde
        graphics.setColor(Color.CYAN);
        graphics.fillRect(0,0,640,400);
        graphics.setColor(Color.GREEN);
        graphics.fillRect(0,400,640,80);
        graphics.setColor(Color.yellow);
        graphics.fillOval(120,90,50,50);

        Teclado teclado= consola.getTeclado();
        teclado.setTipoCursor(Teclado.CURSOR_NULO);
        teclado.leerCaracter();
    }
}
