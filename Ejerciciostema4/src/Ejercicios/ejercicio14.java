package Ejercicios;

import bpc.daw.consola.CapaCanvas;
import bpc.daw.consola.Consola;
import bpc.daw.consola.Teclado;

import java.awt.*;

public class ejercicio14 {
    public static void main(String[] args) {
        int[] x = {250, 296, 460,297,250,203,53,202};
        int[] y ={16,180,221,268,400,268,221,180};
        Consola consola=new Consola();
        CapaCanvas capaCanvas=consola.getCapaCanvas();
        Graphics graphics= capaCanvas.getGraphics();
        Teclado teclado=consola.getTeclado();
        teclado.setTipoCursor(Teclado.CURSOR_NULO);
        graphics.drawPolygon(x,y,8);
        teclado.leerCaracter();
    }
}
