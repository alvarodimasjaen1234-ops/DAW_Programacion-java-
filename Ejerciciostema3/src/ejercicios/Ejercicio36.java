package ejercicios;

import bpc.daw.consola.CapaCanvas;
import bpc.daw.consola.CapaFondo;
import bpc.daw.consola.Consola;
import bpc.daw.consola.Teclado;

import java.awt.*;

public class Ejercicio36 {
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
        int x=0;
        int y=0;

        for (int i = 0; i <50 ; i++) {
            graphics.drawLine(x,0,ancho,y);
            x+=50;
            y+=50;
        }
        teclado.leerCaracter();
    }
}
