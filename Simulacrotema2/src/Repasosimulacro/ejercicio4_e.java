package Repasosimulacro;

import bpc.daw.consola.*;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class ejercicio4_e {
    public static void main(String[] args) {
        //Creo la consola
        Consola consola=new Consola();

        //Crear el cursor
        Teclado teclado= consola.getTeclado();


        //creo la capa texto
        CapaTexto capaTexto= consola.getCapaTexto();
        capaTexto.setColorTexto(Color.YELLOW);

        //Creo la capa fondo
        CapaFondo capaFondo= consola.getCapaFondo();
        FondoColorSolido fondoColorSolido=new FondoColorSolido(Color.BLUE);
        capaFondo.setFondo(fondoColorSolido);

        //Escribe la ruta del archivo
        capaTexto.println("Escribe la ruta del archivo con una imagen");
        String archivo= teclado.leerCadenaCaracteres();

        //Le paso la ruta
        File ruta=new File(archivo);

        try {
            BufferedImage bufferedImage= ImageIO.read(ruta);
            //creo el fondo imagen
            FondoImagen fondoImagen=new FondoImagen(bufferedImage);
            capaFondo.setFondo(fondoImagen);

            //creo el escalado
            fondoImagen.setEscalado(true);

            //salir del programa
            capaTexto.println("Pulse una tecla para salir del programa");
            teclado.leerCaracter();

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
