package Repasosimulacro;

import bpc.daw.consola.CapaCanvas;
import bpc.daw.consola.CapaFondo;
import bpc.daw.consola.Consola;
import bpc.daw.consola.FondoColorSolido;

import java.awt.*;

public class ejercicio7 {
    public static void main(String[] args) {
        //Creo la consola
        Consola consola=new Consola();
        //Creo la capa fondo
        CapaFondo capaFondo= consola.getCapaFondo();
        capaFondo.setFondo(new FondoColorSolido(Color.BLACK));

        //Tooklit creación
        Toolkit toolkit=Toolkit.getDefaultToolkit();
        //Tamaño de la pantalla
        Dimension dimension=toolkit.getScreenSize();
        int ancho= (int) dimension.getWidth();
        int alto= (int) dimension.getHeight();
        int resolucion=toolkit.getScreenResolution();

        //Creo la capa canvas
        CapaCanvas canvas=consola.getCapaCanvas();
        Graphics gf= canvas.getGraphics();

        //Dibujo con graphics
        gf.setColor(Color.GREEN);
        gf.drawLine(0,0,ancho, alto);
        gf.setColor(Color.RED);
        gf.drawLine(ancho,0,0,alto);
        gf.setColor(Color.BLUE);
        gf.drawOval(ancho/2-50,alto/2-50,100,100);

        //Salir de la consola
        try {
            Thread.sleep(10000);

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

    }
}
