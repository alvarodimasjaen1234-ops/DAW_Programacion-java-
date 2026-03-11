package Repasosimulacro;

import bpc.daw.consola.*;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;

public class Ejercicio4_b {
    public static void main(String[] args) {
        //Creo la consola
        Consola consola=new Consola();

        //Creo el teclado nulo
        Teclado teclado= consola.getTeclado();
        teclado.setTipoCursor(Teclado.CURSOR_NULO);

        //Creo la capa fondo y la capa texto
        CapaTexto capaTexto= consola.getCapaTexto();
        CapaFondo capaFondo= consola.getCapaFondo();

        //añado el color a la capa texto y a la capa fondo
        capaTexto.setColorTexto(Color.YELLOW);
        //tengo que crear el color sólido para agregar el color al fondo
        FondoColorSolido fondoColorSolido= new FondoColorSolido(Color.blue);
        capaFondo.setFondo(fondoColorSolido);
        //pregunto al usuario la ruta del un archivo
        capaTexto.println("Dime la ruta de un archivo");
        String archivo=teclado.leerCadenaCaracteres();

        //Le paso la ruta del archivo
        File ruta=new File(archivo);

        try {
           //creo leo la imagen
            BufferedImage im1= ImageIO.read(ruta);

            //creo la capa 1 para pasarle la imagen y sustituirla por el fondo
            FondoImagen imagen= new FondoImagen(im1);
            CapaFondo capaFondo1= consola.getCapaFondo();

            //la pongo escalada
            imagen.setEscalado(true);

            //cambiamos el fondo
            capaFondo1.setFondo(imagen);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

    }
}
