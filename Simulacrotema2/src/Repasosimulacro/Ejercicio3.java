package Repasosimulacro;

import bpc.daw.consola.*;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;

public class Ejercicio3 {
    public static void main(String[] args) {
        //1 creo la consola
        Consola consola=new Consola();

        //Creo el teclado
        Teclado teclado= consola.getTeclado();

        //Le paso la ruta de la imagen
        File file=new File("tiger.jpg");
        try {
            BufferedImage image= ImageIO.read(file);
            //Creo el fondo imagen
            FondoImagen fondoImagen=new FondoImagen(image);
            CapaFondo capaFondo1= consola.getCapaFondo();
            capaFondo1.setFondo(fondoImagen);

            //Creamos la capa texto para que nos devuelva el teclado
            CapaTexto capaTexto= consola.getCapaTexto();
            capaTexto.setColorTexto(Color.WHITE);

            //Ocultar el cursor
            teclado.setTipoCursor(Teclado.CURSOR_NULO);

            //Finalizamos el programa
            capaTexto.println("Pulsa una tecla para salir");
            teclado.leerCaracter();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }












    }
}
