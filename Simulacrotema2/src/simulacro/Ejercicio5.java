package simulacro;

import bpc.daw.consola.*;

import java.awt.*;

public class Ejercicio5 {
    public static void main(String[] args) {
        //1 Creamos la consola
        Consola c1 =new Consola();
        //2 Dibujo con capa canvas
        CapaCanvas canvas=c1.getCapaCanvas();
        Graphics gf=canvas.getGraphics();
        gf.setColor(Color.CYAN);
        gf.fillRect(0,0,640,400);
        gf.setColor(Color.GREEN);
        gf.fillRect(0,400,640,80);
        gf.setColor(Color.yellow);
        gf.fillOval(120,90,50,50);

        Teclado teclado= c1.getTeclado();
        teclado.setTipoCursor(Teclado.CURSOR_NULO);
        teclado.leerCaracter();








    }
}
