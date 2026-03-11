package Repasosimulacro;

import bpc.daw.consola.CapaCanvas;
import bpc.daw.consola.CapaFondo;
import bpc.daw.consola.Consola;
import bpc.daw.consola.FondoColorSolido;

import java.awt.*;

public class ejercicio7_d {
    public static void main(String[] args) {
        //Creo la consola
        Consola consola = new Consola();
        //Capa fondo con el fondo negro
        CapaFondo capaFondo = consola.getCapaFondo();
        FondoColorSolido fondoColorSolido = new FondoColorSolido(Color.BLACK);
        capaFondo.setFondo(fondoColorSolido);

        //Creo el toolkit
        Toolkit toolkit = Toolkit.getDefaultToolkit();

        //Dimensiones de la pantalla
        Dimension dimension = toolkit.getScreenSize();
        int ancho = (int) dimension.getWidth();
        int alto = (int) dimension.getHeight();
        int resolucion = toolkit.getScreenResolution();

        int radio = 50;

        //capa canvas
        CapaCanvas capaCanvas=consola.getCapaCanvas();
        Graphics graphics= capaCanvas.getGraphics();

        graphics.setColor(Color.RED);
        graphics.drawLine(0,0,ancho,alto);
        graphics.setColor(Color.GREEN);
        graphics.drawLine(ancho,0,0,alto);
        graphics.setColor(Color.BLUE);
        graphics.drawOval(ancho/2-50,alto/2-50,100,100);

        try {
            Thread.sleep(10000);
        } catch (InterruptedException e) {
            System.out.println(e.getMessage());
        }


    }
}
