package simulacro;

import bpc.daw.consola.*;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;

public class Ejercicio3 {
    public static void main(String[] args) {
        //1 Creamos la consola
        Consola c1=new Consola();

        //2 Creamos el teclado
        Teclado t= c1.getTeclado();

        //3 Creamos la imagen apartir del archivo
        File archivo=new File("C:\\Users\\Álvaro\\IdeaProjects\\Simulacrotema2\\tiger.jpg");
        try {
            BufferedImage im1= ImageIO.read(archivo);
            //4 Creamos el fondo imagen y lo añadimos al fondo
            FondoImagen imagen= new FondoImagen(im1);
            CapaFondo capa1=c1.getCapaFondo();
            capa1.setFondo(imagen);

            //5 Creamos la capa texto para que nos devuelvan los mensajes
            CapaTexto texto= c1.getCapaTexto();
            texto.setColorTexto(Color.WHITE);

            //6 Ocultar cursor
            t.setTipoCursor(Teclado.CURSOR_NULO);

            //7 Imprimimos el mensaje
            texto.println("Pulsa una tecla para salir");
            t.leerCaracter();
            texto.situarCursor(13,23);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }






    }
}
