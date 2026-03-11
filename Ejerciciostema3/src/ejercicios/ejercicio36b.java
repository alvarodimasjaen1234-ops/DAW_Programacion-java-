package ejercicios;

import bpc.daw.consola.CapaCanvas;
import bpc.daw.consola.CapaFondo;
import bpc.daw.consola.Consola;
import bpc.daw.consola.Teclado;

import java.awt.*;

public class ejercicio36b {
    public static void main(String[] args) {
        Consola consola=new Consola();
        CapaFondo capaFondo= consola.getCapaFondo();
        CapaCanvas capaCanvas=consola.getCapaCanvas();
        Graphics graphics= capaCanvas.getGraphics();
        Toolkit toolkit=Toolkit.getDefaultToolkit();
        Dimension dimension=toolkit.getScreenSize();
        Teclado teclado= consola.getTeclado();
        teclado.setTipoCursor(Teclado.CURSOR_NULO);
        int ancho= dimension.width;
        int alto= dimension.height;
        int ladoCuadrado=alto-50;
        graphics.drawRect(25,25,ladoCuadrado,ladoCuadrado);

        for (int i = 25; i <=ladoCuadrado ; i+=50) {
            graphics.drawLine(i,25,ladoCuadrado+25,i);
        }
        teclado.leerCaracter();
    }
}
