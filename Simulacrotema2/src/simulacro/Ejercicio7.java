package simulacro;

import bpc.daw.consola.*;

import java.awt.*;

public class Ejercicio7 {
    public static void main(String[] args) {
        //1 Creamos la consola
        Consola consola=new Consola();
        CapaFondo capaFondo= consola.getCapaFondo();
        capaFondo.setFondo(new FondoColorSolido(Color.BLACK));

        //Toolkit creación
        Toolkit toolkit= Toolkit.getDefaultToolkit();
        //Tamaño de la pantalla
        Dimension tamañoPantalla=toolkit.getScreenSize();
        int ancho =(int) tamañoPantalla.getWidth();
        int alto= (int) tamañoPantalla.getHeight();
        int resolucion= toolkit.getScreenResolution();

        //radio del círculo
        int radio =50;

        //capa canvas
        CapaCanvas canvas=consola.getCapaCanvas();
        Graphics gf=canvas.getGraphics();

        gf.setColor(Color.RED);
        gf.drawLine(0,0,ancho,alto);
        gf.setColor(Color.GREEN);
        gf.drawLine(ancho,0,0,alto);
        gf.setColor(Color.BLUE);
        gf.drawOval(ancho/2-50,alto/2-50,100,100);


        try {
            Thread.sleep(10000);
        } catch (InterruptedException e) {
            System.out.println(e.getMessage());
        }

    }
}
