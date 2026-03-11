package ejercicios;

import bpc.daw.consola.*;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class ejercicio38b {
    public static void main(String[] args) {
        Consola consola=new Consola();
        CapaFondo capaFondo= consola.getCapaFondo();
        CapaTexto capaTexto= consola.getCapaTexto();
        Teclado teclado= consola.getTeclado();
        CapaCanvas capaCanvas=consola.getCapaCanvas();
        Graphics graphics=capaCanvas.getGraphics();
        Toolkit toolkit=Toolkit.getDefaultToolkit();
        Dimension dimension=toolkit.getScreenSize();

        int ancho = dimension.width;
        int alto = dimension.height;

        capaTexto.println("Introduce la ruta por pantalla");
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
        graphics.setColor(Color.BLACK);

        for (int i = 0; i < alto; i+=5) {
            graphics.drawLine(0,i,ancho,i);
        }
        teclado.leerCaracter();
    }
}
