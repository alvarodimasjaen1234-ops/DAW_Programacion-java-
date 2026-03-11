package Repasosimulacro;

import bpc.daw.consola.*;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class ejercicio4_d {
    public static void main(String[] args) {
        //Creo la consola
        Consola consola = new Consola();

        //Creo el cursor invisible
        Teclado teclado = consola.getTeclado();
        teclado.setTipoCursor(Teclado.CURSOR_NULO);
        //Capa fondo y capa texto
        CapaFondo capaFondo= consola.getCapaFondo();
        CapaTexto capaTexto= consola.getCapaTexto();

        //indico el color del fondo y del texto
        //creo el color del texto
        capaTexto.setColorTexto(Color.YELLOW);
        FondoColorSolido fondoColorSolido=new FondoColorSolido(Color.BLUE);
        capaFondo.setFondo(fondoColorSolido);

        //pregunto al usuario que escriba la ruta de un archivo
        capaTexto.println("Dime la ruta del archivo");
        String ruta=teclado.leerCadenaCaracteres();


        File file = new File(ruta);

        //Leo la imagen
        try {
            BufferedImage bufferedImage = ImageIO.read(file);
            //creo el fondo imagen y lo añadimos
            FondoImagen fondoImagen=new FondoImagen(bufferedImage);
            CapaFondo capaFondo1= consola.getCapaFondo();
            capaFondo.setFondo(fondoImagen);

            //ponemos la imagen escalada
            fondoImagen.setEscalado(true);

            //5 Creamos la capa texto para que nos devuelvan los mensajes
            CapaTexto texto= consola.getCapaTexto();
            texto.setColorTexto(Color.WHITE);

            //6 Ocultar cursor
            teclado.setTipoCursor(Teclado.CURSOR_NULO);

            //7 Imprimimos el mensaje
            texto.println("Pulsa una tecla para salir");
            teclado.leerCaracter();
            texto.situarCursor(13,23);

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
