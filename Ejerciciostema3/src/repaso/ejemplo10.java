package repaso;

import bpc.daw.consola.CapaCanvas;
import bpc.daw.consola.CapaFondo;
import bpc.daw.consola.Consola;
import bpc.daw.consola.Teclado;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class ejemplo10 {
    public static void main(String[] args) {
        Consola consola=new Consola();
        CapaCanvas capaCanvas=consola.getCapaCanvas();
        Graphics graphics= capaCanvas.getGraphics();
        Teclado teclado= consola.getTeclado();
        teclado.setTipoCursor(Teclado.CURSOR_NULO);
        Toolkit toolkit=Toolkit.getDefaultToolkit();
        Dimension dimension=toolkit.getScreenSize();
        int ancho= dimension.width;
        int alto= dimension.height;
        File file=new File("tiger.jpg");
        try {
            BufferedImage bufferedImage= ImageIO.read(file);
            capaCanvas.setAlfa(1);//cambio el canar alfa a 0 para que la primera vez no se vea
            graphics.drawImage(bufferedImage,0,0,ancho,alto,null);
            for (float i=1; i>=0; i-=0.001){
                capaCanvas.setAlfa(i);
                try {
                    Thread.sleep(10);
                } catch (InterruptedException e) {
                    System.out.println(e.getMessage());
                }
            }


            teclado.leerCaracter();
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }

    }
}
