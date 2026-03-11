package simulacro;

import bpc.daw.consola.*;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;

public class Ejercicio8 {
    public static void main(String[] args) {
        //1 Creamos la consola
        Consola c1 = new Consola();
        Graphics g1=c1.getCapaCanvas().getGraphics();
        CapaTexto capaTexto=c1.getCapaTexto();
        capaTexto.situarCursor(0,5);
        capaTexto.println("Pulsa una tecla para intercambiar las fotografías");

        //2 Creamos el teclado
        Teclado t = c1.getTeclado();




        try {
            //3 Creamos la imagen apartir del archivo
            File archivo = new File("C:\\Users\\Álvaro\\IdeaProjects\\Simulacrotema2\\tiger.jpg");

            //Dibujamos la imagen
            BufferedImage im1= ImageIO.read(archivo);
            g1.drawImage(im1,0,50,null);
            //Creamos el fondo imagen y añadimos la imagen
            File archivo2 = new File("C:\\Users\\Álvaro\\IdeaProjects\\Simulacrotema2\\chips.jpg");
            BufferedImage im2= ImageIO.read(archivo2);
            g1.drawImage(im2,750,50,null);
            Teclado teclado=c1.getTeclado();
            teclado.setTipoCursor(Teclado.CURSOR_NULO);
            teclado.leerCaracter();
            capaTexto.cls();
            c1.getCapaCanvas().cls();
            capaTexto.println("Pulsa una tecla para salir");
            g1.drawImage(im2,0,50,null);
            g1.drawImage(im1,750,50,null);

            t.leerCaracter();
        } catch (Exception e) {
            System.out.println(e.getMessage());

        }
    }
}