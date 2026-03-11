package Repasosimulacro;

import bpc.daw.consola.*;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;

public class Ejercicio4_C {
    public static void main(String[] args) {
        //Creo la ocnsola
        Consola consola=new Consola();

        //Creo el fondo y el texto
        CapaFondo capaFondo= consola.getCapaFondo();
        CapaTexto capaTexto= consola.getCapaTexto();

        //Creo el cursor nulo
        Teclado teclado= consola.getTeclado();
        teclado.setTipoCursor(Teclado.CURSOR_NULO);

        //Indico el color del texto
        capaTexto.setColorTexto(Color.YELLOW);

        //Indico el color del fondo
        FondoColorSolido fondoColorSolido=new FondoColorSolido(Color.BLUE);
        capaFondo.setFondo(fondoColorSolido);

        //pregunto al usuario la ruta
        capaTexto.println("Dime la ruta del archivo");
        String ruta=teclado.leerCadenaCaracteres();

        //creo el file
        File archivo=new File(ruta);

        try {
            //Creo el bufferes para leer la imagen
            BufferedImage imagen= ImageIO.read(archivo);

            //creo el fondo y lo añado al fondo
            FondoImagen fondoImagen=new FondoImagen(imagen);
            CapaFondo capaFondo1= consola.getCapaFondo();

            //creo el escalado
            fondoImagen.setEscalado(true);

            //cambio el fondo
            capaFondo1.setFondo(fondoImagen);

            //pulsa una tecla para salir
            capaTexto.println("Pulsa una tecla para salir");
            teclado.leerCaracter();

            }catch (Exception e){
        }
    }
}
