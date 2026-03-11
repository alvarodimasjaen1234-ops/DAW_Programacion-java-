package ejercicios;

import bpc.daw.consola.*;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class ejercicio38 {
    public static void main(String[] args) {
        //creo la consola, la capa fondo,texto,teclado,canvas,graphics,toolkit
        Consola consola=new Consola();
        CapaFondo capaFondo= consola.getCapaFondo();
        CapaTexto capaTexto= consola.getCapaTexto();
        Teclado teclado= consola.getTeclado();
        CapaCanvas capaCanvas=consola.getCapaCanvas();
        Graphics graphics= capaCanvas.getGraphics();
        Toolkit toolkit=Toolkit.getDefaultToolkit();
        //creo dimension para que me duevuelva la resolución completa de mi pantalla
        Dimension dimension=toolkit.getScreenSize();

        //creo en dos variables el alto y el ancho
        int ancho= dimension.width;
        int alto= dimension.height;

        //le pido al usuario que introduzca la ruta de la imagen
        capaTexto.println("Introduce la ruta de una imagen");
        String ruta= teclado.leerCadenaCaracteres();
        File file=new File(ruta);
        try {
            BufferedImage bufferedImage= ImageIO.read(file);
            FondoImagen fondoImagen=new FondoImagen(bufferedImage);
            fondoImagen.setEscalado(true);
            capaTexto.cls();
            teclado.setTipoCursor(Teclado.CURSOR_NULO);
            capaFondo.setFondo(fondoImagen);

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
        //pongo el color para que se vea en negro
        graphics.setColor(Color.BLACK);

        //hago el bucle for y si el alto es menor que la variable i, i va sumando
        for (int i = 0; i <alto ; i+=5) {
            graphics.drawLine(0,i,ancho,i);
        }

        teclado.leerCaracter();
    }
}
