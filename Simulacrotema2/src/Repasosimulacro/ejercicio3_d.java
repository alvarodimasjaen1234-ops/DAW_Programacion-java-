package Repasosimulacro;

import bpc.daw.consola.*;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class ejercicio3_d {
    public static void main(String[] args) {
        //Creo la consola
        Consola consola=new Consola();

        //Creo el teclado
        Teclado teclado= consola.getTeclado();
        teclado.setTipoCursor(Teclado.CURSOR_NULO);

        //Le paso la ruta de la imagen
        File ruta=new File("tiger.jpg");

        try {
            BufferedImage bufferedImage= ImageIO.read(ruta);
            //Creo el fondo
            FondoImagen fondoImagen=new FondoImagen(bufferedImage);
            CapaFondo capaFondo= consola.getCapaFondo();
            capaFondo.setFondo(fondoImagen);

            //Creo la capa texto
            CapaTexto capaTexto= consola.getCapaTexto();
            capaTexto.setColorTexto(Color.WHITE);

            capaTexto.println("Pulsa una tecla para salir");
            teclado.leerCaracter();


        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
