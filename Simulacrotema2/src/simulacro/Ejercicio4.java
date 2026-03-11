package simulacro;

import bpc.daw.consola.*;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class Ejercicio4 {
    public static void main(String[] args) {
      //1 Creamos la consola
        Consola c1=new Consola();

        //Creo la capa texto y la capa fondo
        CapaTexto texto= c1.getCapaTexto();
        CapaFondo fondo= c1.getCapaFondo();

        //declaro el color del texto y del fondo
        texto.setColorTexto(Color.YELLOW);
        FondoColorSolido color=new FondoColorSolido(Color.BLUE);
        fondo.setFondo(color);

        //2 Creamos el teclado
        Teclado t= c1.getTeclado();
        //3 Ocultar cursor
        t.setTipoCursor(Teclado.CURSOR_NULO);

        //5 Creamos la capa texto para que nos devuelvan los mensajes
        texto.println("Escriba la ruta de un archivo con una imagen");
        String ruta= t.leerCadenaCaracteres();

        //6 Creamos la imagen apartir del archivo
        File archivo=new File(ruta);
        try {
            BufferedImage im1= ImageIO.read(archivo);

            //7 Creamos el fondo imagen y lo añadimos al fondo
            FondoImagen imagen= new FondoImagen(im1);
            CapaFondo capa1=c1.getCapaFondo();

            //8 Ponemos primero el escalado para ver los resultados
            imagen.setEscalado(true);

            //9 Cambiamos el fondo
            capa1.setFondo(imagen);

            //10 Terminar el programa
            texto.println("Pulsa una tecla para salir");
            t.leerCaracter();
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }







    }
}
