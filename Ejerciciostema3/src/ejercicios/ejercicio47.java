package ejercicios;

import bpc.daw.consola.*;

import java.awt.*;
import java.util.Random;

public class ejercicio47 {
    public static void main(String[] args) {
        Consola consola=new Consola();
        CapaCanvas capaCanvas=consola.getCapaCanvas();
        Graphics graphics=capaCanvas.getGraphics();
        Toolkit toolkit=Toolkit.getDefaultToolkit();
        Dimension dimension=toolkit.getScreenSize();
        Random random=new Random();
        int numPixelesancho = dimension.width;
        int numPixelesalto = dimension.height;



        for (int i = 0; i <=numPixelesancho ; i+=50) {
                int r= random.nextInt(256);
                int g=random.nextInt(256);
                int b= random.nextInt(256);
                Color color=new Color(r,g,b);
                graphics.setColor(color);

            for (int j = 0; j <=numPixelesancho; j+=50) {
                //dibujo x1 con x2
                graphics.drawLine(i,0,j,numPixelesalto);

            }
        }
        try {
            Thread.sleep(10000);
        }catch (InterruptedException e){
            System.out.println(e.getMessage());
        }
    }
}
