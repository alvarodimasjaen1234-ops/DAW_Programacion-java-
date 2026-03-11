package Repasosimulacro;

import bpc.daw.consola.*;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class ejercicio3_e {
    public static void main(String[] args) {
        //Creo la consola
        Consola consola=new Consola();

        //Crear el cursor
        Teclado teclado= consola.getTeclado();
        teclado.setTipoCursor(Teclado.CURSOR_NULO);

        //creo la capa texto
        CapaTexto capaTexto= consola.getCapaTexto();

        //Creo la capa fondo
        CapaFondo capaFondo= consola.getCapaFondo();

        //Le paso la ruta
        File ruta=new File("tiger.jpg");

        try {
            BufferedImage bufferedImage= ImageIO.read(ruta);
            //creo el fondo imagen
            FondoImagen fondoImagen=new FondoImagen(bufferedImage);
            capaFondo.setFondo(fondoImagen);

            //salir del programa
            capaTexto.println("Pulse una tecla para salir del programa");
            teclado.leerCaracter();

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }


    }
}
