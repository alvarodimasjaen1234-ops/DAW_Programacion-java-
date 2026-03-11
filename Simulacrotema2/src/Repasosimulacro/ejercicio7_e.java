package Repasosimulacro;

import bpc.daw.consola.CapaCanvas;
import bpc.daw.consola.CapaFondo;
import bpc.daw.consola.Consola;
import bpc.daw.consola.FondoColorSolido;

import java.awt.*;

public class ejercicio7_e {
    public static void main(String[] args) {
        //Creo la consola
        Consola consola=new Consola();

        //Creo el fondo negro
        CapaFondo capaFondo= consola.getCapaFondo();
        FondoColorSolido fondoColorSolido=new FondoColorSolido(Color.BLACK);
        capaFondo.setFondo(fondoColorSolido);

        //Creo el tooklit
        Toolkit toolkit=Toolkit.getDefaultToolkit();

        //Creo la altura y el ancho
        Dimension dimension=toolkit.getScreenSize();
        int altura=(int) dimension.getHeight();
        int anchura=(int) dimension.getWidth();
        int resolucion= toolkit.getScreenResolution();

        //digo el radio del círculo
        int radio=50;

        //creo la capa canvas y la grafics
        CapaCanvas capaCanvas=consola.getCapaCanvas();
        Graphics graphics= capaCanvas.getGraphics();

        //dibujo en la pantalla
        graphics.setColor(Color.red);
        graphics.drawLine(0,0,anchura,altura);
        graphics.setColor(Color.GREEN);
        graphics.drawLine(anchura,0,0,altura);
        graphics.setColor(Color.BLUE);
        graphics.drawOval(anchura/2-50,altura/2-50, 100,100);

        try {
            Thread.sleep(10000);
        } catch (InterruptedException e) {
            System.out.println(e.getMessage());
        }




    }
}
