package Repasosimulacro;

import bpc.daw.consola.CapaCanvas;
import bpc.daw.consola.CapaFondo;
import bpc.daw.consola.Consola;
import bpc.daw.consola.FondoColorSolido;

import java.awt.*;

public class ejercicio7_b {
    public static void main(String[] args) {
        //Creo la consola
        Consola consola=new Consola();

        //Creo la capa fondo y el fondo color sólido para que se vea negro
        CapaFondo capaFondo= consola.getCapaFondo();
        FondoColorSolido fondoColorSolido=new FondoColorSolido(Color.BLACK);
        capaFondo.setFondo(fondoColorSolido);

        //Creo toolkit
        Toolkit toolkit=Toolkit.getDefaultToolkit();

        //Le paso las dimensiones de la pantalla
        Dimension dimension=toolkit.getScreenSize();
        int ancho=(int) dimension.getWidth();
        int alto=(int) dimension.getHeight();
        int resolucion=toolkit.getScreenResolution();

        int radio=50;

        //Uso la capa canvas para dibujar
        CapaCanvas capaCanvas=consola.getCapaCanvas();
        //Creo grafhic para dibujar
        Graphics graphics= capaCanvas.getGraphics();
        graphics.setColor(Color.red);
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
