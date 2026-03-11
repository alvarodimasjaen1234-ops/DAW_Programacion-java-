package Repasosimulacro;

import bpc.daw.consola.*;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;

public class Ejercicio4 {
    public static void main(String[] args) {
        //Creamos la consola
        Consola consola=new Consola();

        //Creo el teclado
        Teclado teclado= consola.getTeclado();
        //el cursor nulo
        teclado.setTipoCursor(Teclado.CURSOR_NULO);

        //Creo el fondo y la capa texto
        CapaFondo fondo= consola.getCapaFondo();
        CapaTexto texto= consola.getCapaTexto();

        //declaro el color del texto y el fondo
        //creo el color del texto
        texto.setColorTexto(Color.YELLOW);
        //creo color solido para añadir el color al fondo
        FondoColorSolido fondoColorSolido=new FondoColorSolido(Color.BLUE);
        fondo.setFondo(fondoColorSolido);

        //pregunto al usuario que escriba la ruta de un archivo
        texto.println("Dime la ruta del archivo");
        String ruta=teclado.leerCadenaCaracteres();


        //Le paso la ruta en un file
        File file=new File(ruta);
        try {
            //Lee la imagen
            BufferedImage im1= ImageIO.read(file);

            //Creo el fondo imagen y lo añado al fondo
            FondoImagen imagen=new FondoImagen(im1);
            CapaFondo capa1= consola.getCapaFondo();

            //Ponemos primero el escalado para ver los resultados
            imagen.setEscalado(true);

            //Cambiamos el fondo
            capa1.setFondo(imagen);

            //al pulsar una tecla el programa finalizara
            texto.println("Pulsa una tecla para salir");
            teclado.leerCaracter();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }



    }
}
